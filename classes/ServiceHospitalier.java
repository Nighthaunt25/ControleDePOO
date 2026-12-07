package classes;

import java.util.ArrayList;

/**
 * ServiceHospitalier
 */
public class ServiceHospitalier {

    private String nomService;
    private ArrayList<PersonnelMedical> PersonnelMedical = new ArrayList<PersonnelMedical>();

    public ServiceHospitalier(String nom) {
        this.nomService = nom;
    }

    public void affecterPersonnel(PersonnelMedical p) {
        this.PersonnelMedical.add(p);
    };
}