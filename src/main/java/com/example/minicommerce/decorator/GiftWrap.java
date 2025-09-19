package com.example.minicommerce.decorator;
import com.example.minicommerce.builder.Order;
public class GiftWrap extends CostDecorator {
  public GiftWrap(OrderCost inner){ super(inner); }
  public double total(Order o){ return inner.total(o) + 12.90; }
}
