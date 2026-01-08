/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/*
 * Author: Benoydas Omanadas
 */

public class GeneralPractitioner extends HealthcareProfessional {

    public GeneralPractitioner(String userId, String name, String email,
                               String password, String staffId, String specialty) {
        super(userId, name, email, password, staffId, specialty);
    }

    public Prescription createPrescription(Prescription prescription) {
        return prescription;
    }

    public Referral createReferral(Referral referral) {
        return referral;
    }
}
