package com.codeWithharry.entitie;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Setter
@Getter
@NoArgsConstructor
@ToString
@Table(name="users_register")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer uid;
    private String name;
    private String mobile;
    private String email;
    private String dob;
    private String currentdate;
    private String password;
    
    // OTP related fields with explicit column definitions
    private String otp;
    
    @Column(name = "otp_generated_time")
    private LocalDateTime otpGeneratedTime;
    
    @Column(name = "otp_verified", columnDefinition = "boolean default false")
    private boolean otpVerified;
}