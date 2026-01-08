/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/*
 * Author: Benoydas Omanadas
 */

public class Prescription {

    private String prescriptionId;
    private String dateIssued;
    private String patientCondition;
    private String drug;
    private String dosage;

    public Prescription(String prescriptionId, String dateIssued,
                        String patientCondition, String drug, String dosage) {
        this.prescriptionId = prescriptionId;
        this.dateIssued = dateIssued;
        this.patientCondition = patientCondition;
        this.drug = drug;
        this.dosage = dosage;
    }

    public String getPrescriptionId() {
        return prescriptionId;
    }

    public String getDrug() {
        return drug;
    }

    public String getDosage() {
        return dosage;
    }
}
