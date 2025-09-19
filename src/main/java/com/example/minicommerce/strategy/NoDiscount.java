package com.example.minicommerce.strategy;
import com.example.minicommerce.builder.Order;
public class NoDiscount implements DiscountStrategy {
  public double apply(Order o){ return 0.0; }
}
