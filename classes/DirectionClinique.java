package classes;

import java.util.ArrayList;

import interfaces.Certifiable;

/**
 * DirectionClinique
 */
public class DirectionClinique {

    private ArrayList<PersonnelMedical> PersonnelMedical = new ArrayList<PersonnelMedical>();
    private static DirectionClinique instance;

    private DirectionClinique() {

    }

    public void recruter(PersonnelMedical p) {
        System.out.println(p);
        this.PersonnelMedical.add(p);
        System.out.println(this.PersonnelMedical);
    };

    public Integer calculerMasseSalariale() {
        int masseSalariale = 0;
        for (int i = 0; i < this.PersonnelMedical.size(); i++) {
            masseSalariale += this.PersonnelMedical.get(i).calculerSalaireMensuel();
        }
        return masseSalariale;
    }

    public Integer calculerMasseSalariale(Integer tauxChargesPatronales) {
        int masseSalariale = 0;
        for (int i = 0; i < this.PersonnelMedical.size(); i++) {
            masseSalariale += this.PersonnelMedical.get(i).calculerSalaireMensuel();
        }
        return (masseSalariale * 100) / tauxChargesPatronales;
    }

    public void auditerCertifications() {
        ;
        for (int i = 0; i < this.PersonnelMedical.size(); i++) {
            if (this.PersonnelMedical.get(i) instanceof Certifiable) {
                if (this.PersonnelMedical.get(i).verifierConformite() == false) {
                    this.PersonnelMedical.get(i).renouvelerCertification();
                }
            }
        }
    }

    public static DirectionClinique createInstance() {
        if (instance == null) {
            return instance = new DirectionClinique();
        } else {
            return instance;
        }
    }

}