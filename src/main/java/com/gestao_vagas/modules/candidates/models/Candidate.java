package com.gestao_vagas.modules.candidates.models;

import java.util.UUID;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Candidate {
   
    private UUID id;
    private String name;   
    private String username;
    private String email;
    private String password;
    private String description;
    private String curriculum;

 
    
}

