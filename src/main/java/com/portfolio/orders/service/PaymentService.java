package com.portfolio.orders.service;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class PaymentService {
 public boolean authorize(String customerId, BigDecimal amount){
   return amount.signum()>0 && amount.compareTo(new BigDecimal("100000"))<0;
 }
}
