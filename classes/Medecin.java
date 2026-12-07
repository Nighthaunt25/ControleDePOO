package classes;

import java.util.Arrays;

import interfaces.Prescripteur;

/**
 * Medecin
 */
public class Medecin extends PersonnelMedical implements Prescripteur {
    private String specialite;
    private Integer tauxHoraire;

    public Medecin() {
        super();
        this.specialite = "0";
        this.tauxHoraire = 0;
    }

    public Medecin(String specialite, Integer taux) {
        super();
        this.specialite = specialite;
        this.tauxHoraire = taux;
    }

    @Override
    public Boolean verifierConformite() {
        if (heuresTravaillées <= 220) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void renouvelerCertification() {
        System.out.println("medecin renouveller");
    }

    public String[] emettreOrdonnance(String nomPatient, String medicament) {
        String[] ordonance = { nomPatient, medicament };
        System.out.println(Arrays.toString(ordonance));
        return ordonance;
    }

    public Integer calculerSalaireMensuel() {
        if (heuresTravaillées > 160) {
            return (heuresTravaillées * tauxHoraire) + 500;
        } else {
            return heuresTravaillées * tauxHoraire;
        }
    }

}