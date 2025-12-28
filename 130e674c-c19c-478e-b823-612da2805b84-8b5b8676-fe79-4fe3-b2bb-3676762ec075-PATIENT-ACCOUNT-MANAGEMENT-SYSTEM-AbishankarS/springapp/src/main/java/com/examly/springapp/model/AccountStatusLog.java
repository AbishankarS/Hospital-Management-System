package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class AccountStatusLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String status;

    @ManyToOne
    @JoinColumn(name = "user_account_id")
    private UserAccount userAccount;

    // Constructors
    public AccountStatusLog() {}

    public AccountStatusLog(String status, UserAccount userAccount) {
        this.status = status;
        this.userAccount = userAccount;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public UserAccount getUserAccount() { return userAccount; }
    public void setUserAccount(UserAccount userAccount) { this.userAccount = userAccount; }
}
