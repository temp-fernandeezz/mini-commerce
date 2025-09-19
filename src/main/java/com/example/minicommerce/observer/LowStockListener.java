package com.example.minicommerce.observer;
public class LowStockListener implements InventoryListener {
  public void onLowStock(String sku, int qty){ System.out.println("[ALERTA] SKU "+sku+" com baixo estoque: "+qty); }
}
