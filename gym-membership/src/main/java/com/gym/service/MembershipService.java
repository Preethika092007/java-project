package com.gym.service;

import com.gym.model.*;
import com.gym.repository.MembershipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MembershipService {
    
    @Autowired
    private MembershipRepository membershipRepository;

    public Membership createMembership(String memberName, String type) {
        Membership membership;
        if ("MONTHLY".equals(type)) {
            membership = new MonthlyMembership(memberName);
        } else {
            membership = new AnnualMembership(memberName);
        }
        membership.register();
        return membershipRepository.save(membership);
    }

    public List<Membership> getAllMemberships() {
        return membershipRepository.findAll();
    }

    public Optional<Membership> getMembershipById(Long id) {
        return membershipRepository.findById(id);
    }

    public double renewMembership(Long id) {
        Optional<Membership> membership = membershipRepository.findById(id);
        if (membership.isPresent()) {
            double cost = membership.get().renew();
            membershipRepository.save(membership.get());
            return cost;
        }
        return 0;
    }

    public void trackAttendance(Long id) {
        Optional<Membership> membership = membershipRepository.findById(id);
        if (membership.isPresent()) {
            membership.get().trackAttendance();
            membershipRepository.save(membership.get());
        }
    }

    public List<Membership> getActiveMemberships() {
        return membershipRepository.findByIsActiveTrue();
    }
}