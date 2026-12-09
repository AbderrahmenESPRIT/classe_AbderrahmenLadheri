package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
public class EquipeController {

    IEquipeService equipeService;

    @PostMapping("/add")
    public Equipe addEquipe(@RequestBody EquipeDTO dto) {
        Equipe equipe = new Equipe();
        copierChamps(dto, equipe);
        return equipeService.addEquipe(equipe);
    }

    @PutMapping("/update")
    public Equipe updateEquipe(@RequestBody EquipeDTO dto) {
        Equipe equipe = equipeService.getEquipeById(dto.id());
        if (equipe == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipe introuvable");
        }
        copierChamps(dto, equipe);         // la liste des projets n'est pas ecrasee
        return equipeService.updateEquipe(equipe);
    }

    /** Copie uniquement les champs autorises du DTO vers l'entite. */
    private void copierChamps(EquipeDTO dto, Equipe equipe) {
        equipe.setNom(dto.nom());
        equipe.setSpecialite(dto.specialite());
        if (dto.entreprise() != null && dto.entreprise().id() != null) {
            Entreprise entreprise = new Entreprise();   // reference par id uniquement
            entreprise.setId(dto.entreprise().id());
            equipe.setEntreprise(entreprise);
        } else {
            equipe.setEntreprise(null);
        }
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public Equipe getEquipeById(@PathVariable Long id) {
        return equipeService.getEquipeById(id);
    }

    @GetMapping("/all")
    public List<Equipe> getAllEquipes() {
        return equipeService.getAllEquipes();
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<Equipe> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return equipeService.getEquipesByEntreprise(entrepriseId);
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public Equipe assignEquipeToEntreprise(@PathVariable Long equipeId, @PathVariable Long entrepriseId) {
        return equipeService.assignEquipeToEntreprise(equipeId, entrepriseId);
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public Equipe assignEquipeToProjet(@PathVariable Long equipeId, @PathVariable Long projetId) {
        return equipeService.assignEquipeToProjet(equipeId, projetId);
    }
}
