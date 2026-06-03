package org.example.ex_03.service;

import org.example.ex_03.model.dto.OrderRequest;
import org.example.ex_03.model.entity.Order;
import org.example.ex_03.model.entity.OrderStatus;

import java.util.List;

public interface OrderService {

    Order createOrder(OrderRequest request);

    List<Order> myOrders();

    List<Order> getAllOrders();

    Order updateStatus(Long id,
                       OrderStatus status);
}