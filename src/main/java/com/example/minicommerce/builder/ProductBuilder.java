package com.example.minicommerce.builder;
public class ProductBuilder {
  private String sku, name; private double price;
  public ProductBuilder sku(String s){ this.sku=s; return this; }
  public ProductBuilder name(String n){ this.name=n; return this; }
  public ProductBuilder price(double p){ this.price=p; return this; }
  public Product build(){ return new Product(sku, name, price); }
}
