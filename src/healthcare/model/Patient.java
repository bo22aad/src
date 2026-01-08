/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/*
 * Author: Benoydas Omanadas
 */

public class Patient {

    private String patientId;
    private String name;
    private String dateOfBirth;
    private String medicalHistory;

    public Patient(String patientId, String name, String dateOfBirth, String medicalHistory) {
        this.patientId = patientId;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.medicalHistory = medicalHistory;
    }

    public void createAppointment() {
        // Appointment creation placeholder
    }

    public void cancelAppointment(String appointmentId) {
        // Cancel appointment placeholder
    }

    public String viewAppointments() {
        return "Appointments for patient: " + patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }
}
