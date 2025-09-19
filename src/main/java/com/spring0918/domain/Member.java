package com.spring0918.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String name;

//  @ManyToOne(fetch = FetchType.LAZY)
//  @ManyToOne
//  @JoinColumn(name = "team_id")
//  private Team team;

  @ManyToOne(fetch = FetchType.LAZY)
  // Member라는 테이블에 subscription_id 라는 컬럼이 생김. 이 컬럼이 Team 테이블의 PK 참조
  @JoinColumn(name = "subscription_id")
  private Subscription subscription;

  @Builder
  public Member(Long id, String name) {
    this.id = id;
    this.name = name;
  }

}