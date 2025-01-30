package com.example.thymeleaf_basics.model;


import org.springframework.stereotype.Component;

public class Employee {
    private String employeeName;
    private int mobileNo;


    private int empSalary;

    public Employee(String employeeName, int mobileNo, int empSalary) {
        this.employeeName = employeeName;
        this.mobileNo = mobileNo;
        this.empSalary= empSalary;
    }

    public int getEmpSalary() {
        return empSalary;
    }

    public void setEmpSalary(int empSalary) {
        this.empSalary = empSalary;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public int getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(int mobileNo) {
        this.mobileNo = mobileNo;
    }
}


