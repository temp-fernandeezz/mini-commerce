package com.example.minicommerce.template;
import com.example.minicommerce.builder.Order;
public class StandardFulfillment extends FulfillmentTemplate {
  protected void pick(Order o){ System.out.println("Separando itens padrão."); }
  protected void pack(Order o){ System.out.println("Embalando padrão."); }
  protected void ship(Order o){ System.out.println("Enviando por PAC."); }
}
