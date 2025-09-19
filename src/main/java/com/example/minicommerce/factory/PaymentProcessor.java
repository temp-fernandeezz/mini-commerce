package com.example.minicommerce.factory;
import com.example.minicommerce.builder.Order;
public interface PaymentProcessor { boolean charge(Order order, double total); }
