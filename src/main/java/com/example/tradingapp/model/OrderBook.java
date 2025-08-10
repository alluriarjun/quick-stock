package com.example.tradingapp.model;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicInteger;
import com.example.tradingapp.model.Order;

public class OrderBook {
    final PriorityQueue<Order> buyOrders = new PriorityQueue<>(
            Comparator.comparingDouble((Order o) -> -o.getPrice()).thenComparingLong(Order::getTimestamp));
    final PriorityQueue<Order> sellOrders = new PriorityQueue<>(
            Comparator.comparingDouble(Order::getPrice).thenComparingLong(Order::getTimestamp));

    public synchronized void addOrder(Order order) {
        if (order.getType() == OrderType.BUY) buyOrders.add(order);
        else sellOrders.add(order);
    }

    public synchronized void removeOrder(Order order) {
        if (order.getType() == OrderType.BUY) buyOrders.remove(order);
        else sellOrders.remove(order);
    }

    public synchronized List<Trade> matchOrders(AtomicInteger tradeIdGen) {
        List<Trade> trades = new ArrayList<>();
        while (!buyOrders.isEmpty() && !sellOrders.isEmpty()) {
            Order buy = buyOrders.peek();
            Order sell = sellOrders.peek();

            if (buy.getPrice() >= sell.getPrice()) {
                int quantity = Math.min(buy.getQuantity(), sell.getQuantity());
                double price = sell.getPrice();

                trades.add(new Trade(tradeIdGen.getAndIncrement(), TradeType.BUY,
                        buy.getOrderId(), sell.getOrderId(), buy.getSymbol(), quantity, price));

                buy.setQuantity(buy.getQuantity() - quantity);
                sell.setQuantity(sell.getQuantity() - quantity);


                if (buy.getQuantity() == 0) buyOrders.poll();
                if (sell.getQuantity() == 0) sellOrders.poll();
            } else break;
        }
        return trades;
    }
}