package com.example.tradingapp.service;

import com.example.tradingapp.model.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class TradingService {
    private final Map<String, OrderBook> orderBooks = new ConcurrentHashMap<>();
    private final Map<Integer, Order> allOrders = new ConcurrentHashMap<>();
    private final List<Trade> allTrades = Collections.synchronizedList(new ArrayList<>());
    private final AtomicInteger orderIdGen = new AtomicInteger(1);
    private final AtomicInteger tradeIdGen = new AtomicInteger(1);

    public int placeOrder(OrderType type, int userId, String symbol, int quantity, double price) {
        Order order = new Order(orderIdGen.getAndIncrement(), userId, type, symbol, quantity, price,
                System.currentTimeMillis(), OrderStatus.ACCEPTED);
        allOrders.put(order.getOrderId(), order);
        orderBooks.computeIfAbsent(symbol, k -> new OrderBook()).addOrder(order);
        allTrades.addAll(orderBooks.get(symbol).matchOrders(tradeIdGen));
        return order.getOrderId();
    }

    public boolean cancelOrder(int orderId) {
        Order order = allOrders.get(orderId);
        if (order != null && order.getStatus() == OrderStatus.ACCEPTED) {
            order.setStatus(OrderStatus.CANCELED);
            orderBooks.get(order.getSymbol()).removeOrder(order);
            return true;
        }
        return false;
    }

    public Order getOrder(int orderId) {
        return allOrders.get(orderId);
    }

    public List<Trade> getTrades() {
        return allTrades;
    }
}
