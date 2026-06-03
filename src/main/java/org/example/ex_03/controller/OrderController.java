package org.example.ex_03.controller;

import lombok.RequiredArgsConstructor;
import org.example.ex_03.model.dto.OrderRequest;
import org.example.ex_03.model.dto.UpdateStatusRequest;
import org.example.ex_03.model.entity.Order;
import org.example.ex_03.service.OrderService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public Order createOrder(
            @RequestBody OrderRequest request) {

        return orderService.createOrder(request);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('CUSTOMER')")
    public List<Order> myOrders() {

        return orderService.myOrders();
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('STAFF','ADMIN')")
    public List<Order> getAllOrders() {

        return orderService.getAllOrders();
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('STAFF')")
    public Order updateStatus(
            @PathVariable Long id,
            @RequestBody UpdateStatusRequest request) {

        return orderService.updateStatus(
                id,
                request.getStatus()
        );
    }
}
