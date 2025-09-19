package com.example.minicommerce.observer;
import java.util.*;
public class Inventory {
  private final Map<String,Integer> stock = new HashMap<>();
  private final List<InventoryListener> listeners = new ArrayList<>();
  public void addListener(InventoryListener l){ listeners.add(l); }
  public void add(String sku, int qty){ stock.merge(sku, qty, Integer::sum); }
  public void consume(String sku, int qty){
    stock.computeIfPresent(sku,(k,v)-> v-qty);
    int current = stock.getOrDefault(sku,0);
    if(current <= 2){ listeners.forEach(l -> l.onLowStock(sku,current)); }
  }
}
