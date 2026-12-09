package tn.esprit.backend.dto;

/**
 * Donnees acceptees par l'API pour une entreprise.
 * Le client ne peut envoyer QUE ces champs : il ne peut pas toucher aux relations (equipes).
 */
public record EntrepriseDTO(Long id, String nom, String adresse) {
}
