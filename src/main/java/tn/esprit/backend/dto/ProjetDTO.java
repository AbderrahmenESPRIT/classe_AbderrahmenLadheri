package tn.esprit.backend.dto;

/**
 * Donnees acceptees par l'API pour un projet (sans les listes equipes / projetsDetailles).
 */
public record ProjetDTO(Long id, String sujet) {
}
