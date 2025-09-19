package com.example.minicommerce.decorator;
import com.example.minicommerce.builder.Order;
public abstract class CostDecorator implements OrderCost {
  protected final OrderCost inner;
  protected CostDecorator(OrderCost inner){ this.inner = inner; }
  public abstract double total(Order o);
}
