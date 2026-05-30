package com.gestao_vagas.modules.candidates.application.result;

import java.util.UUID;

import com.gestao_vagas.modules.candidates.models.Candidate;

public record CreateCandidateResult(
    UUID id,
    String name,
    String username,
    String email,
    String password,
    String description,
    String curriculum) {

    public static CreateCandidateResult from(Candidate candidate) {
        return new CreateCandidateResult(
            candidate.getId(),
            candidate.getName(),
            candidate.getUsername().getValue(),
            candidate.getEmail().getValue(),
            candidate.getPassword(),
            candidate.getDescription(),
            candidate.getCurriculum());
    }   
}
