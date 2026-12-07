package classes;

import interfaces.Certifiable;

/**
 * Infirmier
 */
public class Infirmier extends PersonnelMedical implements Certifiable {

    private Integer indiceGrade;
    private Integer heuresNuit;

    public Infirmier() {
        super();
        this.indiceGrade = 1;
        this.heuresNuit = 0;
    }

    public Boolean verifierConformite(){
        return true;
    }

    @Override 
    public void renouvelerCertification(){
        System.out.println("infirmier renouveler");
    }

    public void setGrade(Integer value){
        if (value > 0 || value < 4) {
            this.indiceGrade = value;
        }
    }
    public Integer calculerSalaireMensuel(){
        return (heuresTravaillées * 22 * indiceGrade) + (heuresNuit * 15);
    }

    @Override
    public void enregistrerGarde(Integer heures) {
        super.enregistrerGarde(heures);
        heuresTravaillées += 2;
    }
}