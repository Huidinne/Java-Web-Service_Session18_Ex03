package org.example.ex_03.repository;

import org.example.ex_03.model.entity.Order;
import org.example.ex_03.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository
        extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);
}

