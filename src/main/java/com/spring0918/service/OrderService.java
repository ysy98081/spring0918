package com.spring0918.service;

import com.spring0918.domain.Order;
import com.spring0918.dto.OrderResponse;
import com.spring0918.repository.OrderRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
  private final OrderRepository orderRepository;

  public Long join(Order order) {
    validateDuplicateOrder(order);
    orderRepository.save(order);
    return order.getId();
  }

  public List<OrderResponse> findOrders() {
    return orderRepository.findAll().stream()
        .map(OrderResponse::new)
        .toList();
  }

  private void validateDuplicateOrder(Order order) {
    orderRepository.findByName(order.getName())
        .ifPresent(m -> {
          throw new IllegalStateException("이미 존재하는 주문입니다: " + order.getName());
        });
  }
}
