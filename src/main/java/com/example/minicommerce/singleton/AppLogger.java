package com.example.minicommerce.singleton;
public class AppLogger {
  private static final AppLogger INSTANCE = new AppLogger();
  private AppLogger() {}
  public static AppLogger get() { return INSTANCE; }
  public void info(String msg){ System.out.println("[INFO] " + msg); }
}
