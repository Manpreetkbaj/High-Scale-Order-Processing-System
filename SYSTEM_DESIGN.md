# High-Scale Order Processing — System Design

## Requirements
Support high write throughput, prevent duplicate orders, preserve per-order sequencing, tolerate partial failure, and scale horizontally.

## Architecture
API -> PostgreSQL + Kafka(orderId key) -> Order Processor
                                    -> Inventory
                                    -> Payment
                                    -> Completion

## Important patterns
- idempotency by orderId
- Kafka partition key = orderId
- optimistic locking via @Version
- atomic inventory decrement using CAS
- asynchronous processing
- Saga-style workflow
- compensation required in production when payment fails after reservation

## Production-grade evolution
Split into Order, Inventory and Payment microservices.
Use transactional outbox to avoid DB/Kafka dual-write risk.
Use Redis for external idempotency keys.
Use retry topics and DLQ.
Introduce bulkheads, circuit breakers and timeouts.
Add inventory reservation expiry.
Add exactly-once business semantics through idempotent state transitions.

## 100K orders/sec
Partition Kafka heavily, shard inventory by SKU, avoid centralized locks, use asynchronous DB writes, partition operational data, and keep read models separate using CQRS.
