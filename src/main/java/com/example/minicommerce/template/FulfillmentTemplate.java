package com.example.minicommerce.template;
import com.example.minicommerce.builder.Order;
public abstract class FulfillmentTemplate {
  public final void fulfill(Order o){
    pick(o); pack(o); ship(o);
  }
  protected abstract void pick(Order o);
  protected abstract void pack(Order o);
  protected abstract void ship(Order o);
}
