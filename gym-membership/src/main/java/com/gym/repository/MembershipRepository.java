package com.gym.repository;

import com.gym.model.Membership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MembershipRepository extends JpaRepository<Membership, Long> {
    List<Membership> findByIsActiveTrue();
    List<Membership> findByMemberNameContaining(String name);
}