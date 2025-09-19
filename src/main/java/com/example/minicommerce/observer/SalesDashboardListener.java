package com.example.minicommerce.observer;
public class SalesDashboardListener implements InventoryListener {
  public void onLowStock(String sku, int qty){ System.out.println("[Dashboard] Atualizar card de estoque do "+sku); }
}
