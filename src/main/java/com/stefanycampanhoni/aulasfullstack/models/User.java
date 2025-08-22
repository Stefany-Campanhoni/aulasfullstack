package com.stefanycampanhoni.aulasfullstack.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Entity(name = "user_profile")
public class User {

    @Id
    private Long id;
    private String name;
    private String cpf;
    private String password;
    private String email;
}
