package com.portfolio.orders.service;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class InventoryServiceTest {
 @Test void reservationIsAtomic(){
   var s=new InventoryService();
   assertTrue(s.reserve("SKU-1",9999));
   assertFalse(s.reserve("SKU-1",2));
 }
}
