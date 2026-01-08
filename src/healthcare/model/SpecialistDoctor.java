/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/*
 * Author: Benoydas Omanadas
 */

public class SpecialistDoctor extends HealthcareProfessional {

    public SpecialistDoctor(String userId, String name, String email,
                            String password, String staffId, String specialty) {
        super(userId, name, email, password, staffId, specialty);
    }

    public String viewReferralDetails(String referralId) {
        return "Viewing referral details for referral: " + referralId;
    }
}
