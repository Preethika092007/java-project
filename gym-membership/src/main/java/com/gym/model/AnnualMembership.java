package com.gym.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("ANNUAL")
public class AnnualMembership extends Membership {
    private static final double ANNUAL_FEE = 500.0;
    private static final double RENEWAL_DISCOUNT = 0.15; // 15% discount

    public AnnualMembership() {}

    public AnnualMembership(String memberName) {
        super(memberName, LocalDate.now().plusYears(1));
    }

    @Override
    public void register() {
        setActive(true);
        setValidityDate(LocalDate.now().plusYears(1));
    }

    @Override
    public double renew() {
        setValidityDate(getValidityDate().plusYears(1));
        return ANNUAL_FEE * (1 - RENEWAL_DISCOUNT);
    }

    @Override
    public String getMembershipType() {
        return "Annual";
    }
}