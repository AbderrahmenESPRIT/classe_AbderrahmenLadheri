package tn.esprit.backend.dto;

/**
 * Donnees acceptees par l'API pour une equipe.
 * L'entreprise est referencee uniquement par son id ; la liste des projets n'est pas modifiable ici
 * (on utilise l'endpoint /equipe/assign-projet/...).
 */
public record EquipeDTO(Long id, String nom, String specialite, RefDTO entreprise) {
}
