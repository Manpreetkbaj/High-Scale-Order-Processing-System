package com.portfolio.orders.entity;
import com.portfolio.orders.model.*;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity @Table(name="orders", uniqueConstraints=@UniqueConstraint(columnNames="order_id"))
public class OrderEntity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="order_id") private String orderId;
 private String customerId; private String sku; private int quantity; private BigDecimal unitPrice;
 @Enumerated(EnumType.STRING) private OrderStatus status;
 @Version private long version;
 protected OrderEntity(){}
 public OrderEntity(OrderRequest r){orderId=r.orderId();customerId=r.customerId();sku=r.sku();
 quantity=r.quantity();unitPrice=r.unitPrice();status=OrderStatus.RECEIVED;}
 public String getOrderId(){return orderId;} public String getCustomerId(){return customerId;}
 public String getSku(){return sku;} public int getQuantity(){return quantity;}
 public BigDecimal getUnitPrice(){return unitPrice;} public OrderStatus getStatus(){return status;}
 public void setStatus(OrderStatus s){status=s;}
}
