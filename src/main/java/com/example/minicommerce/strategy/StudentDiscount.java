package com.example.minicommerce.strategy;
import com.example.minicommerce.builder.Order;
public class StudentDiscount implements DiscountStrategy {
  public double apply(Order o){ return o.subtotal() * 0.10; }
}
