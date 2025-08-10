package com.example.tradingapp.controller;

import com.example.tradingapp.dto.request.OrderRequest;
import com.example.tradingapp.model.Order;
import com.example.tradingapp.service.TradingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private TradingService tradingService;

    @PostMapping
    public ResponseEntity<Integer> placeOrder(@RequestBody OrderRequest request) {
        int orderId = tradingService.placeOrder(request.getType(), request.getUserId(),
                request.getSymbol(), request.getQuantity(), request.getPrice());
        return ResponseEntity.ok(orderId);
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<String> cancelOrder(@PathVariable int orderId) {
        boolean success = tradingService.cancelOrder(orderId);
        return ResponseEntity.ok(success ? "Canceled" : "Failed");
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrder(@PathVariable int orderId) {
        return ResponseEntity.ok(tradingService.getOrder(orderId));
    }

    @PostMapping("/batch")
    public ResponseEntity<int[]> placeBatchOrders(@RequestBody List<OrderRequest> requests) {
        int[] orderIds = requests.stream()
                .mapToInt(req -> tradingService.placeOrder(
                        req.getType(), req.getUserId(), req.getSymbol(), req.getQuantity(), req.getPrice()))
                .toArray();
        return ResponseEntity.ok(orderIds);
    }
}