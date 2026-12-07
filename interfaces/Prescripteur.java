package interfaces;


/**
 * Prescripteur
 */
public interface Prescripteur {

    public String[] emettreOrdonnance(String nomPatient, String medicament);
}