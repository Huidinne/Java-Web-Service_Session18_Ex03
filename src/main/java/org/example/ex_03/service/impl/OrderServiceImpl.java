package org.example.ex_03.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.ex_03.model.entity.*;
import org.example.ex_03.repository.OrderRepository;
import org.example.ex_03.repository.ProductRepository;
import org.example.ex_03.service.OrderService;
import org.springframework.stereotype.Service;
import org.example.ex_03.model.dto.OrderItemRequest;
import org.example.ex_03.model.dto.OrderRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Override
    public Order createOrder(OrderRequest request) {

        Authentication auth =
                SecurityContextHolder.getContext()
                        .getAuthentication();

        User user = (User) auth.getPrincipal();

        Order order = new Order();

        order.setUser(user);
        order.setCreatedDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);

        List<OrderItem> items = new ArrayList<>();

        double total = 0;

        for (OrderItemRequest dto : request.getItems()) {

            Product product =
                    productRepository.findById(dto.getProductId())
                            .orElseThrow();

            OrderItem item = new OrderItem();

            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(dto.getQuantity());
            item.setPriceBuy(product.getPrice());

            total += product.getPrice() *
                    dto.getQuantity();

            items.add(item);
        }

        order.setOrderItems(items);
        order.setTotalMoney(total);

        return orderRepository.save(order);
    }

    @Override
    public List<Order> myOrders() {

        Authentication auth =
                SecurityContextHolder.getContext()
                        .getAuthentication();

        User user = (User) auth.getPrincipal();

        return orderRepository.findByUser(user);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order updateStatus(Long id,
                              OrderStatus status) {

        Order order =
                orderRepository.findById(id)
                        .orElseThrow();

        order.setStatus(status);

        return orderRepository.save(order);
    }
}
