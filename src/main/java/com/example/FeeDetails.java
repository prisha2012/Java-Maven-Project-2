package com.example;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "FEEDETAILS")
public class FeeDetails {

    @Id
    @Column(name = "RECEIPTNO")
    private int receiptNo;

    @Column(name = "FEE_DATE", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date feeDate;

    @Column(name = "FEE_MONTH", nullable = false, length = 20)
    private String feeMonth;

    @Column(name = "AMOUNT", nullable = false)
    private double amount;

    @ManyToOne
    @JoinColumn(name = "ROLL")
    private StudentDetails student;

    // Getters and Setters
    public int getReceiptNo() { return receiptNo; }
    public void setReceiptNo(int receiptNo) { this.receiptNo = receiptNo; }

    public Date getFeeDate() { return feeDate; }
    public void setFeeDate(Date feeDate) { this.feeDate = feeDate; }

    public String getFeeMonth() { return feeMonth; }
    public void setFeeMonth(String feeMonth) { this.feeMonth = feeMonth; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public StudentDetails getStudent() { return student; }
    public void setStudent(StudentDetails student) { this.student = student; }
}
