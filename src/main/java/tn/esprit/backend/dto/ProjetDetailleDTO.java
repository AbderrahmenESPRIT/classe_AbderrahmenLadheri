package tn.esprit.backend.dto;

import java.time.LocalDate;

/**
 * Donnees acceptees par l'API pour un projet detaille.
 * Le projet parent est reference uniquement par son id.
 */
public record ProjetDetailleDTO(Long id,
                                String description,
                                String technologie,
                                Double coutProvisoire,
                                LocalDate dateDebut,
                                RefDTO projet) {
}
