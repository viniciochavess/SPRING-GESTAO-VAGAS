package com.gestao_vagas.modules.candidates.interfaces.rest;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.gestao_vagas.modules.candidates.communications.Request.CreateCandidate;
import com.gestao_vagas.modules.candidates.communications.Response.ResponseCandidate;
import com.gestao_vagas.modules.candidates.services.CandidateServices;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/candidates")
@AllArgsConstructor

public class CandidateController {
    private final CandidateServices candidateServices;

    @PostMapping("")
    public ResponseEntity<ResponseCandidate> createCandidate(@RequestBody @Valid CreateCandidate candidate) {
      
        ResponseCandidate responseCandidate = candidateServices.createCandidate(candidate);
      
        return ResponseEntity.ok(responseCandidate);
    }
    
    
}
