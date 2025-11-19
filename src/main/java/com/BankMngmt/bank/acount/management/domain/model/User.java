package com.BankMngmt.bank.acount.management.domain.model;

import java.util.Set;

public class User {
    private Long id;
    private String username;
    private String password;
    private boolean blocked;
    private Set<Role> roles;
    private Set<Permission> permissions;
    private BankAccount bankAccount;

    // Getters, setters, constructors
}
