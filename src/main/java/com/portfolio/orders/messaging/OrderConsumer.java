package com.portfolio.orders.messaging;
import com.portfolio.orders.model.OrderEvent;
import com.portfolio.orders.service.OrderWorkflowService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
@Component
public class OrderConsumer {
 private final OrderWorkflowService workflow;
 public OrderConsumer(OrderWorkflowService workflow){this.workflow=workflow;}
 @KafkaListener(topics="${app.kafka.order-topic}")
 public void consume(OrderEvent event){workflow.process(event.orderId());}
}
