package com.example.ia_bank.dto;

import com.example.ia_bank.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    private String name;
    private String cpf;
    private String email;
    private String password;
    private User.Role role;
}
