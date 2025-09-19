package com.example.minicommerce.decorator;
import com.example.minicommerce.builder.Order;
public class ExpressShipping extends CostDecorator {
  public ExpressShipping(OrderCost inner){ super(inner); }
  public double total(Order o){ return inner.total(o) + 29.90; }
}
