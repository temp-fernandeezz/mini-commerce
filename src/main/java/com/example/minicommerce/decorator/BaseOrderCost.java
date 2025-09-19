package com.example.minicommerce.decorator;
import com.example.minicommerce.builder.Order;
public class BaseOrderCost implements OrderCost {
  public double total(Order o){ return o.subtotal() - o.discount(); }
}
