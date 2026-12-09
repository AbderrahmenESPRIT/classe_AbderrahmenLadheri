package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ProjetDetaille addProjetDetaille(@RequestBody ProjetDetailleDTO dto) {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        copierChamps(dto, projetDetaille);
        return projetDetailleService.addProjetDetaille(projetDetaille);
    }

    @PutMapping("/update")
    public ProjetDetaille updateProjetDetaille(@RequestBody ProjetDetailleDTO dto) {
        ProjetDetaille projetDetaille = projetDetailleService.getProjetDetailleById(dto.id());
        if (projetDetaille == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Projet detaille introuvable");
        }
        copierChamps(dto, projetDetaille);
        return projetDetailleService.updateProjetDetaille(projetDetaille);
    }

    /** Copie uniquement les champs autorises du DTO vers l'entite. */
    private void copierChamps(ProjetDetailleDTO dto, ProjetDetaille projetDetaille) {
        projetDetaille.setDescription(dto.description());
        projetDetaille.setTechnologie(dto.technologie());
        projetDetaille.setCoutProvisoire(dto.coutProvisoire());
        projetDetaille.setDateDebut(dto.dateDebut());
        if (dto.projet() != null && dto.projet().id() != null) {
            Projet projet = new Projet();                // reference par id uniquement
            projet.setId(dto.projet().id());
            projetDetaille.setProjet(projet);
        }
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetaille getProjetDetailleById(@PathVariable Long id) {
        return projetDetailleService.getProjetDetailleById(id);
    }

    @GetMapping("/all")
    public List<ProjetDetaille> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetaille> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId);
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetaille assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId);
    }
}
