package com.example.minicommerce.strategy;
import com.example.minicommerce.builder.Order;
public interface DiscountStrategy { double apply(Order order); }
