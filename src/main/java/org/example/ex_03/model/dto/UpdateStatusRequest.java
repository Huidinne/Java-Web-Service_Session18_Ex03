package org.example.ex_03.model.dto;


import lombok.Data;
import org.example.ex_03.model.entity.OrderStatus;

@Data
public class UpdateStatusRequest {

    private OrderStatus status;
}
