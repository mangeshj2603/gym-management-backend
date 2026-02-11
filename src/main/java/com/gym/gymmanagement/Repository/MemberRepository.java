package com.gym.gymmanagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gym.gymmanagement.entity.Member;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {


    List<Member> findByNameContainingIgnoreCase(String name);

}
