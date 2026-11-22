$(function () {
  // Highlight the navigation link for the current page
  var currentPage = window.location.pathname.split('/').pop() || 'index.html';
  $('.navbar-nav .nav-link').each(function () {
    if ($(this).attr('href') === currentPage) {
      $(this).addClass('active').attr('aria-current', 'page');
    }
  });

  // Promotional cards: make the whole card navigate to its product page
  $('.promo-card').on('click', function () {
    var target = $(this).data('href');
    if (target) {
      window.location.href = target;
    }
  });
  $('.promo-card').on('keypress', function (e) {
    if (e.which === 13) {
      $(this).trigger('click');
    }
  });

  // Mortgage estimator (only present on mortgage.html)
  $('#mortgageForm').on('submit', function (e) {
    e.preventDefault();
    var amount = parseFloat($('#loanAmount').val());
    var years = parseInt($('#termYears').val(), 10);
    var rate = parseFloat($('#interestRate').val());

    if (isNaN(amount) || isNaN(years) || isNaN(rate) || amount <= 0 || years <= 0 || rate < 0) {
      $('#calcResult').removeClass('text-success').addClass('text-danger')
        .text('Please enter a valid loan amount, term and interest rate.');
      return;
    }

    var monthlyRate = rate / 100 / 12;
    var months = years * 12;
    var payment = monthlyRate === 0
      ? amount / months
      : amount * monthlyRate / (1 - Math.pow(1 + monthlyRate, -months));

    $('#calcResult').removeClass('text-danger').addClass('text-success')
      .text('Estimated monthly repayment: £' + payment.toFixed(2) +
            ' (illustrative only, not a formal offer)');
  });
});
