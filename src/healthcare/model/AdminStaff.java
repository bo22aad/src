/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/*
 * Author: Benoydas Omanadas
 */

public class AdminStaff extends User {

    public AdminStaff(String userId, String name, String email, String password) {
        super(userId, name, email, password);
    }

    public Patient registerPatient(Patient patient) {
        return patient;
    }

    public void checkInPatient(String patientId) {
        // Check-in logic placeholder
    }

    public String generateReport() {
        return "Administrative report generated.";
    }
}
