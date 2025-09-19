package com.example.minicommerce.builder;
import java.util.*;
public class Order {
  private final List<Product> items; private double discountApplied;
  public Order(List<Product> items){ this.items = items; }
  public List<Product> items(){ return items; }
  public void setDiscountApplied(double v){ this.discountApplied = v; }
  public double subtotal(){ return items.stream().mapToDouble(Product::price).sum(); }
  public double discount(){ return discountApplied; }
}
