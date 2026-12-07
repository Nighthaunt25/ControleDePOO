import classes.*;

/**
 * Main
 */
public class Main {

    public static void main(String[] args) {
        DirectionClinique direction = DirectionClinique.createInstance();
        ServiceHospitalier service = new ServiceHospitalier("Urgence");
        Medecin medecin = new Medecin("dentiste", 65);
        Infirmier infirmier = new Infirmier();
        infirmier.setGrade(2);
        direction.recruter(medecin);
        direction.recruter(infirmier);
        service.affecterPersonnel(infirmier);
        service.affecterPersonnel(medecin);
        medecin.enregistrerGarde(230);
        infirmier.enregistrerGarde(40);
        medecin.emettreOrdonnance("pierre", "prosaque");
        direction.auditerCertifications();
        System.err.println(direction.calculerMasseSalariale());
    }
}