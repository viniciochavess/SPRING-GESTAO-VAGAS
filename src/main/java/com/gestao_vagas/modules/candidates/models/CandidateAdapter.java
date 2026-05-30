package com.gestao_vagas.modules.candidates.models;

import com.gestao_vagas.modules.candidates.entities.CandidateEntity;

public class CandidateAdapter {
    
    private CandidateAdapter() {
        throw new IllegalStateException("Classe de adaptação não pode ser instanciada");
    }

    public static CandidateEntity toEntity(Candidate candidate) {
        CandidateEntity candidateEntity = new CandidateEntity();
        candidateEntity.setId(candidate.getId());
        candidateEntity.setName(candidate.getName());
        candidateEntity.setUsername(candidate.getUsername());
        candidateEntity.setEmail(candidate.getEmail());
        candidateEntity.setPassword(candidate.getPassword());
        candidateEntity.setDescription(candidate.getDescription());
        candidateEntity.setCurriculum(candidate.getCurriculum());
        return candidateEntity;
    }

    public static Candidate toModel(CandidateEntity candidateEntity) {
        Candidate candidate = new Candidate();
        candidate.setId(candidateEntity.getId());
        candidate.setName(candidateEntity.getName());
        candidate.setUsername(candidateEntity.getUsername());
        candidate.setEmail(candidateEntity.getEmail());
        candidate.setPassword(candidateEntity.getPassword());
        candidate.setDescription(candidateEntity.getDescription());
        candidate.setCurriculum(candidateEntity.getCurriculum());
        return candidate;
    }
    
}
