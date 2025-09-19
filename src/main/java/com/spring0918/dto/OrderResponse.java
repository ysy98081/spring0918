package com.spring0918.dto;

import com.spring0918.domain.Order;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Builder
public class OrderResponse {
  private Long id;
  private String name;
  private String number;
  private List<ProductResponse> products;
  private DeliveryResponse delivery;

  public OrderResponse(Order order) {
    this.id = order.getId();
    this.name = order.getName();
    this.number = order.getNumber();
    this.products = order.getProducts().stream().map(ProductResponse::new).toList();
    this.delivery = new DeliveryResponse(order.getDelivery());
  }
}
