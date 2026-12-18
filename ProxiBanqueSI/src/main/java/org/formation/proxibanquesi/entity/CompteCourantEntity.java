
package org.formation.proxibanquesi.entity;

import jakarta.persistence.Entity;

@Entity
public class CompteCourantEntity extends CompteEntity {

    private double decouvertAutorise = 1000.0;

    public CompteCourantEntity() {
    }

    public double getDecouvertAutorise() {
        return decouvertAutorise;
    }

    public void setDecouvertAutorise(double decouvertAutorise) {
        this.decouvertAutorise = decouvertAutorise;
    }
}
