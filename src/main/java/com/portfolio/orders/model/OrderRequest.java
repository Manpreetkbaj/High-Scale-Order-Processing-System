package com.portfolio.orders.model;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record OrderRequest(@NotBlank String orderId,@NotBlank String customerId,@NotBlank String sku,
                           @Positive int quantity,@NotNull @Positive BigDecimal unitPrice){}
