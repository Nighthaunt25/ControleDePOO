package classes;

import interfaces.Certifiable;

/**
 * PersonnelMedical
 */
public abstract class PersonnelMedical implements Certifiable {
    protected String matricule;
    protected String nom;
    protected Integer heuresTravaillées;
    protected static Integer effectifTotal = 0;
    protected BadgeAcces badgeAcces;
    public PersonnelMedical (){
        this.matricule = "0";
        this.nom = "0";
        this.heuresTravaillées = 0;
        this.badgeAcces = new BadgeAcces();
        effectifTotal += 1;
    }
    public Boolean verifierConformite(){
        return true;
    }
    public void renouvelerCertification(){
        System.out.println("");
    }
    public PersonnelMedical (String matricule, String nom, Integer heuresTravaillées){
        this.matricule = matricule;
        this.nom = nom;
        this.heuresTravaillées = heuresTravaillées;
        effectifTotal += 1;
    }
    public static Integer getEffectifTotal(){
        return effectifTotal;
    }
    public void enregistrerGarde(Integer heures){
        if (heures > 0) {
            this.heuresTravaillées += heures;
        }
    }
    public abstract Integer calculerSalaireMensuel();
}