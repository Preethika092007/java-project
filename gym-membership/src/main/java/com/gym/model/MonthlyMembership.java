package com.gym.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("MONTHLY")
public class MonthlyMembership extends Membership {
    private static final double MONTHLY_FEE = 50.0;
    private static final double RENEWAL_DISCOUNT = 0.05; // 5% discount

    public MonthlyMembership() {}

    public MonthlyMembership(String memberName) {
        super(memberName, LocalDate.now().plusMonths(1));
    }

    @Override
    public void register() {
        setActive(true);
        setValidityDate(LocalDate.now().plusMonths(1));
    }

    @Override
    public double renew() {
        setValidityDate(getValidityDate().plusMonths(1));
        return MONTHLY_FEE * (1 - RENEWAL_DISCOUNT);
    }

    @Override
    public String getMembershipType() {
        return "Monthly";
    }
}