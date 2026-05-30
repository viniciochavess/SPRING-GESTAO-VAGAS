package com.gestao_vagas.modules.candidates.application.command;

public record CreateCandidateCommand(
    String name,
    String username,
    String email,
    String password,
    String description,
    String curriculum) {
}
