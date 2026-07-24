package com.guru.springSecurityApp.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.stereotype.Service;

@Entity
@Data
public class Users {

    @Id
    private int id;
    private String username;
    private String password;
}
