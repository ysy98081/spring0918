package com.spring0918.dto;

import com.spring0918.domain.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Builder
public class ProductResponse {
  private Long id;
  private String name;
  private int count;

  public ProductResponse(Product product) {
    this.id = product.getId();
    this.name = product.getName();
    this.count = product.getCount();
  }
}
