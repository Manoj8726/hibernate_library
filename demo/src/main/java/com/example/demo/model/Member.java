package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int memberId;
    private String memberName;
    private String phoneNumber;

    public Member() {}

    public Member( String name, String phone) {
        
        this.memberName = name;
        this.phoneNumber = phone;
    }

    public int getMemberId() {
        return memberId;
    }
}