package com.example.minicommerce.factory;
import com.example.minicommerce.builder.Order;
public class CreditCardProcessor implements PaymentProcessor {
  public boolean charge(Order order, double total){ System.out.println("Cartão cobrado: R$"+total); return true; }
}
