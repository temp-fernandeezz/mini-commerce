package com.example.minicommerce.factory;
public class PaymentProcessorFactory {
  public static PaymentProcessor of(String method){
    return switch (method.toLowerCase()){
      case "pix" -> new PixProcessor();
      case "credit" -> new CreditCardProcessor();
      default -> throw new IllegalArgumentException("Pagamento não suportado: " + method);
    };
  }
}
