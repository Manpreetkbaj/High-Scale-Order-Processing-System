package com.portfolio.orders.service;
import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class InventoryService {
 private final ConcurrentHashMap<String, AtomicInteger> stock = new ConcurrentHashMap<>();
 public InventoryService(){
   stock.put("SKU-1", new AtomicInteger(10000));
   stock.put("SKU-2", new AtomicInteger(5000));
 }
 public boolean reserve(String sku,int qty){
   AtomicInteger available=stock.computeIfAbsent(sku,k->new AtomicInteger(0));
   while(true){
     int current=available.get();
     if(current<qty) return false;
     if(available.compareAndSet(current,current-qty)) return true;
   }
 }
}
