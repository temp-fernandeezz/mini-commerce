package com.example.minicommerce.factory;
import com.example.minicommerce.builder.Order;
public class PixProcessor implements PaymentProcessor {
  public boolean charge(Order order, double total){ System.out.println("PIX pago: R$"+total); return true; }
}
