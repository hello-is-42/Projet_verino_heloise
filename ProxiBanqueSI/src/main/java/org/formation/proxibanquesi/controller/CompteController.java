package org.formation.proxibanquesi.controller;

import org.formation.proxibanquesi.entity.CompteEntity;
import org.formation.proxibanquesi.service.CompteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comptes")
public class CompteController {

    private final CompteService compteService;

    public CompteController(CompteService compteService) {
        this.compteService = compteService;
    }

    @GetMapping
    public List<CompteEntity> getAllComptes() {
        return compteService.recupererTousLesComptes();
    }

    @GetMapping("/{id}")
    public CompteEntity getCompte(@PathVariable Long id) {
        return compteService.rechercherCompte(id);
    }

    @PostMapping
    public CompteEntity ajouterCompte(@RequestBody CompteEntity compte) {
        return compteService.sauvegarderCompte(compte);
    }

    @PostMapping("/virement")
    public void effectuerVirement(
            @RequestParam Long idSource,
            @RequestParam Long idDestination,
            @RequestParam double montant) {
        compteService.effectuerVirement(idSource, idDestination, montant);
    }
}