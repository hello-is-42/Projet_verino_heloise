package org.formation.proxibanquesi.entity;

import jakarta.persistence.*;
import org.formation.proxibanquesi.enums.TypeClient;

import java.util.ArrayList;
import java.util.List;

@Entity
public class ClientEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;


    @Enumerated(EnumType.STRING)
    private TypeClient type;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private CompteCourantEntity CompteCourantEntity;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private CompteEpargneEntity CompteEpargneEntity;

    @OneToMany(mappedBy = "client")
    private List<CarteBancaireEntity> cartes = new ArrayList<>();

    // Constructeur vide obligatoire pour JPA
    public ClientEntity() {
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public TypeClient getType() {
        return type;
    }

    public void setType(TypeClient type) {
        this.type = type;
    }

    public CompteCourantEntity getCompteCourantEntity() {
        return CompteCourantEntity;
    }

    public void setCompteCourantEntity(CompteCourantEntity CompteCourantEntity) {
        this.CompteCourantEntity = CompteCourantEntity;
    }

    public CompteEpargneEntity getCompteEpargneEntity() {
        return CompteEpargneEntity;
    }

    public void setCompteEpargneEntity(CompteEpargneEntity CompteEpargneEntity) {
        this.CompteEpargneEntity = CompteEpargneEntity;
    }

    public List<CarteBancaireEntity> getCartes() {
        return cartes;
    }

    public void setCartes(List<CarteBancaireEntity> cartes) {
        this.cartes = cartes;
    }
}
