package com.portfolio.orders.service;
import com.portfolio.orders.entity.OrderEntity;
import com.portfolio.orders.model.*;
import com.portfolio.orders.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;

@Service
public class OrderApplicationService {
 private final OrderRepository repo; private final KafkaTemplate<String,OrderEvent> kafka; private final String topic;
 public OrderApplicationService(OrderRepository repo,KafkaTemplate<String,OrderEvent> kafka,
   @Value("${app.kafka.order-topic}") String topic){this.repo=repo;this.kafka=kafka;this.topic=topic;}
 @Transactional
 public OrderEntity create(OrderRequest r){
   if(repo.existsByOrderId(r.orderId())) return repo.findByOrderId(r.orderId()).orElseThrow();
   OrderEntity entity=repo.save(new OrderEntity(r));
   kafka.send(topic,r.orderId(),new OrderEvent(r.orderId(),r.customerId(),r.sku(),r.quantity(),
      r.unitPrice(),OrderStatus.RECEIVED,Instant.now()));
   return entity;
 }
}
