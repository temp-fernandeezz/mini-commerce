package com.example.minicommerce.strategy;
import com.example.minicommerce.builder.Order;
public class BlackFridayDiscount implements DiscountStrategy {
  public double apply(Order o){ return Math.min(200.0, o.subtotal() * 0.25); }
}
