package com.gestao_vagas.modules.candidates.models;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Candidate {
   
    private UUID id;
    private String name;   
    private String username;
    private String email;
    private String password;
    private String description;
    private String curriculum;

   public void setName(String name) {
    if (name == null || name.isEmpty() || name.isBlank()) {
        throw new IllegalArgumentException("Nome é obrigatório");
    }
    if (name.length() < 3 || name.length() > 100) {
        throw new IllegalArgumentException("Nome deve ter entre 3 e 100 caracteres");
    }
    this.name = name;
   } 
   public void setUsername(String username) {
    if (username == null || username.isEmpty() || username.isBlank()) {
        throw new IllegalArgumentException("Username é obrigatório");
    }
    if (username.length() < 3 || username.length() > 100) {
        throw new IllegalArgumentException("Username deve ter entre 3 e 100 caracteres");
    }
    this.username = username;
   }
   public void setEmail(String email) {
    if (email == null || email.isEmpty() || email.isBlank()) {
        throw new IllegalArgumentException("Email é obrigatório");
    }
    if (email.length() < 3 || email.length() > 100) {
        throw new IllegalArgumentException("Email deve ter entre 3 e 100 caracteres");
    }
    this.email = email;
   }
   public void setPassword(String password) {
    if (password == null || password.isEmpty() || password.isBlank()) {
        throw new IllegalArgumentException("Senha é obrigatória");
    }
    if (password.length() < 6 || password.length() > 100) {
        throw new IllegalArgumentException("Senha deve ter entre 8 e 100 caracteres");
    }
    this.password = password;
   }
   public void setDescription(String description) {
    if (description == null || description.isEmpty() || description.isBlank()) {
        throw new IllegalArgumentException("Descrição é obrigatória");
    }
    if (description.length() < 3 || description.length() > 100) {
        throw new IllegalArgumentException("Descrição deve ter entre 3 e 100 caracteres");
    }
    this.description = description;
   }
   public void setCurriculum(String curriculum) {
    if (curriculum == null || curriculum.isEmpty() || curriculum.isBlank()) {
        throw new IllegalArgumentException("Currículo é obrigatório");
    }
    if (curriculum.length() < 3 || curriculum.length() > 100) {
        throw new IllegalArgumentException("Currículo deve ter entre 3 e 100 caracteres");
    }
    this.curriculum = curriculum;
   }
   public void setId(UUID id) {
    if (id == null) {
        UUID uuid = UUID.randomUUID();
        this.id = uuid;
    } else {
        this.id = id;
    }
   }
  
    
}

