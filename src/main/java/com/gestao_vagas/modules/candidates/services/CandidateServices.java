package com.gestao_vagas.modules.candidates.services;

import java.util.Optional;
import org.springframework.stereotype.Service;
import com.gestao_vagas.modules.candidates.communications.Request.CreateCandidate;
import com.gestao_vagas.modules.candidates.communications.Response.ResponseCandidate;
import com.gestao_vagas.modules.candidates.entities.CandidateEntity;
import com.gestao_vagas.modules.candidates.erros.UserAlreadyExists;
import com.gestao_vagas.modules.candidates.models.Candidate;
import com.gestao_vagas.modules.candidates.models.CandidateAdapter;
import com.gestao_vagas.modules.candidates.repositories.CandidateRepository;
import lombok.AllArgsConstructor;


@Service
@AllArgsConstructor
public class CandidateServices {

    private final CandidateRepository candidateRepository;


    public ResponseCandidate createCandidate(CreateCandidate createCandidate) {
        Candidate candidate = new Candidate();
        candidate.setName(createCandidate.getName());
        candidate.setUsername(createCandidate.getUsername());
        candidate.setEmail(createCandidate.getEmail());
        candidate.setPassword(createCandidate.getPassword());
        candidate.setDescription(createCandidate.getDescription());
        candidate.setCurriculum(createCandidate.getCurriculum());
      
      
      CandidateEntity candidateEntity = CandidateAdapter.toEntity(candidate);

      Optional<CandidateEntity> candidateEntityOptional = candidateRepository.findByEmail(candidate.getEmail());
      if (candidateEntityOptional.isPresent()) {
        throw new UserAlreadyExists("Usuário já existe");
      }
      candidateEntityOptional = candidateRepository.findByUsername(candidate.getUsername());
      if (candidateEntityOptional.isPresent()) {
        throw new UserAlreadyExists("Usuário já existe");
      }
      candidateRepository.save(candidateEntity);
      ResponseCandidate responseCandidate = new ResponseCandidate();
      responseCandidate.setId(candidateEntity.getId());
      responseCandidate.setName(candidateEntity.getName());
      responseCandidate.setUsername(candidateEntity.getUsername());
      responseCandidate.setEmail(candidateEntity.getEmail());
      responseCandidate.setPassword(candidateEntity.getPassword());
      responseCandidate.setDescription(candidateEntity.getDescription());
      responseCandidate.setCurriculum(candidateEntity.getCurriculum());

      return responseCandidate;
    }
    
}
