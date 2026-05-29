package com.gestao_vagas.modules.candidates.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.gestao_vagas.modules.candidates.communications.Request.CreateCandidate;
import com.gestao_vagas.modules.candidates.communications.Response.ResponseCandidate;

import jakarta.validation.Valid;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/candidates")
public class CandidateController {

    @PostMapping("")
    public ResponseEntity<ResponseCandidate> createCandidate(@RequestBody @Valid CreateCandidate candidate) {
      
       ResponseCandidate response = new ResponseCandidate(
        UUID.randomUUID(),
        candidate.getName(),
        candidate.getUsername(),
        candidate.getEmail(),
        candidate.getPassword(),
        candidate.getDescription(),
        candidate.getCurriculum()
       );
        
        
      
        return ResponseEntity.ok(response);
    }
    
    
}
