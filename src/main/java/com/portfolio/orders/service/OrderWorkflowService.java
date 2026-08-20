package com.portfolio.orders.service;
import com.portfolio.orders.entity.OrderEntity;
import com.portfolio.orders.model.OrderStatus;
import com.portfolio.orders.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Service
public class OrderWorkflowService {
 private final OrderRepository repo; private final InventoryService inventory; private final PaymentService payments;
 public OrderWorkflowService(OrderRepository repo,InventoryService inventory,PaymentService payments){
   this.repo=repo;this.inventory=inventory;this.payments=payments;
 }
 @Transactional
 public void process(String orderId){
   OrderEntity o=repo.findByOrderId(orderId).orElseThrow();
   if(o.getStatus()==OrderStatus.COMPLETED) return;
   if(!inventory.reserve(o.getSku(),o.getQuantity())){
     o.setStatus(OrderStatus.FAILED); return;
   }
   o.setStatus(OrderStatus.INVENTORY_RESERVED);
   BigDecimal total=o.getUnitPrice().multiply(BigDecimal.valueOf(o.getQuantity()));
   if(!payments.authorize(o.getCustomerId(),total)){
     o.setStatus(OrderStatus.FAILED); return;
   }
   o.setStatus(OrderStatus.PAID);
   o.setStatus(OrderStatus.COMPLETED);
 }
}
