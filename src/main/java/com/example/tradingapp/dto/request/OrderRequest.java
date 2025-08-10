package com.example.tradingapp.dto.request;

import com.example.tradingapp.model.OrderType;
import lombok.Data;

@Data
public class OrderRequest {
    private int userId;
    private OrderType type;
    private String symbol;
    private int quantity;
    private double price;
}