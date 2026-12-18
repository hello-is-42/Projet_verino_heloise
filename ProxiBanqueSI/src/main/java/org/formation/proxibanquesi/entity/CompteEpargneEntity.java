package org.formation.proxibanquesi.entity;

import jakarta.persistence.Entity;

@Entity
public class CompteEpargneEntity extends CompteEntity {

    private double tauxRemuneration = 0.03;

    public CompteEpargneEntity() {
    }

    public double getTauxRemuneration() {
        return tauxRemuneration;
    }

    public void setTauxRemuneration(double tauxRemuneration) {
        this.tauxRemuneration = tauxRemuneration;
    }
}
