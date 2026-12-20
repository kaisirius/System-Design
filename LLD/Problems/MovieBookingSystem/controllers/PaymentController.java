package LLD.Problems.MovieBookingSystem.controllers;

import LLD.Problems.MovieBookingSystem.models.User;
import LLD.Problems.MovieBookingSystem.services.PaymentService;

public class PaymentController {
  // Service to handle payment-related logic
  private final PaymentService paymentService;

  public PaymentController(PaymentService paymentService) {
      this.paymentService = paymentService;
  }

  public void processPayment(final int bookingId, final User user) throws Exception {
      paymentService.processPayment(bookingId, user);
  }
}
