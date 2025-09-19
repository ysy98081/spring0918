package com.spring0918.dto;

import com.spring0918.domain.Delivery;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Builder
public class DeliveryResponse {
  private Long id;
  private String address;

  public DeliveryResponse(Delivery delivery) {
    this.id = delivery.getId();
    this.address = delivery.getAddress();
  }
}
