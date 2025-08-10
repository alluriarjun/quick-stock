package com.example.tradingapp.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private int orderId;
    private int userId;
    private OrderType type;
    private String symbol;
    private int quantity;
    private double price;
    private long timestamp;
    private OrderStatus status;
}