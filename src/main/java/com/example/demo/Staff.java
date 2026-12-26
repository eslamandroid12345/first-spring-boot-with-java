package com.example.demo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public class Staff {

    @NotBlank(message = "Staff name can not be blank")
    private String staffName;
    @NotBlank(message = "Staff title can not be blank")
    private String staffTitle;
    @Positive(message = "Staff salary must be greater than zero")
    private double staffSalary;

    public Staff(String staffName, double staffSalary, String staffTitle) {
        this.staffName = staffName;
        this.staffSalary = staffSalary;
        this.staffTitle = staffTitle;
    }

    public Staff() {
//        this.id = UUID.randomUUID().toString();//universally unique identifier
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public double getStaffSalary() {
        return staffSalary;
    }

    public void setStaffSalary(double staffSalary) {
        this.staffSalary = staffSalary;
    }

    public String getStaffTitle() {
        return staffTitle;
    }

    public void setStaffTitle(String staffTitle) {
        this.staffTitle = staffTitle;
    }
}
