/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/*
 * Author: Benoydas Omanadas
 */

public abstract class HealthcareProfessional extends User {

    protected String staffId;
    protected String specialty;

    public HealthcareProfessional(String userId, String name, String email,
                                  String password, String staffId, String specialty) {
        super(userId, name, email, password);
        this.staffId = staffId;
        this.specialty = specialty;
    }

    public String viewPatientRecord(String patientId) {
        return "Viewing record for patient: " + patientId;
    }

    public String getStaffId() {
        return staffId;
    }

    public String getSpecialty() {
        return specialty;
    }
}
