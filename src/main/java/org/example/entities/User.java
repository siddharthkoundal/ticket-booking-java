package org.example.entities;

import java.util.List;

public class User {
    private String userId;
    private String userName;
    private String password;
    private String hashPassword;
    private List<Ticket> ticketsBooked;
}
