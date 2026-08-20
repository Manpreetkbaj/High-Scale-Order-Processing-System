package com.portfolio.orders.model;
import java.math.BigDecimal;
import java.time.Instant;
public record OrderEvent(String orderId,String customerId,String sku,int quantity,BigDecimal unitPrice,
                         OrderStatus status,Instant eventTime){}
