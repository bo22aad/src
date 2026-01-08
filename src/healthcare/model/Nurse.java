/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/*
 * Author: Benoydas Omanadas
 */

public class Nurse extends User {

    public Nurse(String userId, String name, String email, String password) {
        super(userId, name, email, password);
    }

    public void recordPatientVitals(String patientId, String vitals) {
        // Record vitals placeholder
    }
}
