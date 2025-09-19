package com.spring0918.repository;

import com.spring0918.domain.Member;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
  Optional<Object> findByName(String name);

//  @Query("SELECT m FROM Member m JOIN FETCH m.team")
//  List<Member> findAllByTeamIsNotNull();

  @Query("SELECT m FROM Member m JOIN FETCH m.subscription")
  List<Member> findAllBySubscriptionIsNotNull();
}
