package com.spring0918.controller;

import com.spring0918.domain.Order;
import com.spring0918.dto.OrderResponse;
import com.spring0918.service.OrderService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class OrderController {
  private final OrderService orderService;

  @GetMapping("/orders")
  public List<OrderResponse> getOrders() {
    return orderService.findOrders();
  }
}
