package com.example.minicommerce.template;
import com.example.minicommerce.builder.Order;
public class FragileFulfillment extends FulfillmentTemplate {
  protected void pick(Order o){ System.out.println("Separando com etiquetas FRÁGIL."); }
  protected void pack(Order o){ System.out.println("Embalagem com isopor + bolha."); }
  protected void ship(Order o){ System.out.println("Enviando por transportadora especializada."); }
}
