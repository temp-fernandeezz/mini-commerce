package com.example.minicommerce.builder;
import java.util.*;
public class OrderBuilder {
  private final List<Product> items = new ArrayList<>();
  public OrderBuilder add(Product p){ items.add(p); return this; }
  public Order build(){ return new Order(List.copyOf(items)); }
}
