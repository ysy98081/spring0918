package com.spring0918.dto;

import com.spring0918.domain.Subscription;
import java.util.List;
import lombok.Builder;
import lombok.Getter;

@Getter
public class SubscriptionResponseDto {
  private final Long id;
  private final String name;
  private final List<MemberResponseDto> members;

  @Builder
  public SubscriptionResponseDto(Long id, String name, List<MemberResponseDto> members) {
    this.id = id;
    this.name = name;
    this.members = members;
  }

  // 엔티티 → DTO 변환용
  public static SubscriptionResponseDto from(Subscription subscription) {
    return SubscriptionResponseDto.builder()
        .id(subscription.getId())
        .name(subscription.getName())
        .members(subscription.getMembers()
            .stream()
            .map(MemberResponseDto::from)
            .toList())
        .build();
  }
}
