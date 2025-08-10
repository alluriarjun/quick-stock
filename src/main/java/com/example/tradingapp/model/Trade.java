package com.example.tradingapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Trade {
    private int tradeId;
    private TradeType type;
    private int buyerOrderId;
    private int sellerOrderId;
    private String symbol;
    private int quantity;
    private double price;
    private long timestamp;

    public Trade(int andIncrement, TradeType tradeType, int orderId, int orderId1, String symbol, int quantity, double price) {
        this.tradeId = andIncrement;
        this.type = tradeType;
        this.buyerOrderId = orderId;
        this.sellerOrderId = orderId1;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.timestamp = System.currentTimeMillis();
    }
}