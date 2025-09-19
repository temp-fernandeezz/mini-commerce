package com.example.minicommerce.singleton;
public class AppConfig {
  private static final AppConfig INSTANCE = new AppConfig();
  private AppConfig() {}
  public static AppConfig get() { return INSTANCE; }
  public String currency() { return "BRL"; }
}
