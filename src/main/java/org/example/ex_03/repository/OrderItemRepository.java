package org.example.ex_03.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.example.ex_03.model.entity.OrderItem;

public interface OrderItemRepository
        extends JpaRepository<OrderItem, Long> {
}

