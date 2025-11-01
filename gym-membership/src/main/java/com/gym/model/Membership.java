package com.gym.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "membership_type")
public abstract class Membership {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "member_name")
    private String memberName;
    
    @Column(name = "validity_date")
    private LocalDate validityDate;
    
    @Column(name = "attendance_count")
    private int attendanceCount;
    
    @Column(name = "is_active")
    private boolean isActive;

    protected Membership() {}
    
    protected Membership(String memberName, LocalDate validityDate) {
        this.memberName = memberName;
        this.validityDate = validityDate;
        this.attendanceCount = 0;
        this.isActive = true;
    }

    public abstract void register();
    public abstract double renew();
    public abstract String getMembershipType();

    public void trackAttendance() {
        if (isActive && validityDate.isAfter(LocalDate.now())) {
            this.attendanceCount++;
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getMemberName() { return memberName; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    
    public LocalDate getValidityDate() { return validityDate; }
    public void setValidityDate(LocalDate validityDate) { this.validityDate = validityDate; }
    
    public int getAttendanceCount() { return attendanceCount; }
    public void setAttendanceCount(int attendanceCount) { this.attendanceCount = attendanceCount; }
    
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}