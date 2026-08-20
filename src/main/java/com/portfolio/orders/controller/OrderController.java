package com.portfolio.orders.controller;
import com.portfolio.orders.entity.OrderEntity;
import com.portfolio.orders.model.OrderRequest;
import com.portfolio.orders.repository.OrderRepository;
import com.portfolio.orders.service.OrderApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/orders")
public class OrderController {
 private final OrderApplicationService service; private final OrderRepository repo;
 public OrderController(OrderApplicationService service,OrderRepository repo){this.service=service;this.repo=repo;}
 @PostMapping @ResponseStatus(HttpStatus.ACCEPTED)
 public OrderEntity create(@Valid @RequestBody OrderRequest r){return service.create(r);}
 @GetMapping("/{orderId}")
 public OrderEntity get(@PathVariable String orderId){return repo.findByOrderId(orderId).orElseThrow();}
}
