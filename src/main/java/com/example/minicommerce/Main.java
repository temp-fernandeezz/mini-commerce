package com.example.minicommerce;

import com.example.minicommerce.builder.*;
import com.example.minicommerce.decorator.*;
import com.example.minicommerce.factory.*;
import com.example.minicommerce.observer.*;
import com.example.minicommerce.strategy.*;
import com.example.minicommerce.template.*;
import com.example.minicommerce.singleton.*;

public class Main {
  public static void main(String[] args) {
    AppLogger.get().info("Moeda: " + AppConfig.get().currency());

    // Estoque + observers
    Inventory inv = new Inventory();
    inv.addListener(new LowStockListener());
    inv.addListener(new SalesDashboardListener());

    var p1 = new ProductBuilder().sku("SKU-1").name("Mouse").price(99.9).build();
    var p2 = new ProductBuilder().sku("SKU-2").name("Teclado").price(199.9).build();

    inv.add(p1.sku(), 3);
    inv.add(p2.sku(), 5);

    // Pedido
    Order order = new OrderBuilder().add(p1).add(p2).build();

    // Strategy de desconto
    DiscountStrategy discount = new StudentDiscount(); // troque para BlackFridayDiscount/NoDiscount
    double d = discount.apply(order);
    order.setDiscountApplied(d);

    // Decorator de custos
    OrderCost cost = new BaseOrderCost();
    cost = new GiftWrap(cost);
    cost = new ExpressShipping(cost);
    double total = cost.total(order);

    // Pagamento via Factory
    PaymentProcessor processor = PaymentProcessorFactory.of("pix");
    boolean ok = processor.charge(order, total);

    // Consome estoque e dispara observers
    if (ok) {
      inv.consume(p1.sku(), 1);
      inv.consume(p2.sku(), 1);
    }

    // Fulfillment via Template Method
    FulfillmentTemplate fulfillment = new StandardFulfillment();
    fulfillment.fulfill(order);

    AppLogger.get().info("Subtotal: " + order.subtotal() + " | Desconto: " + order.discount() + " | Total: " + total);
  }
}
