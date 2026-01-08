/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.controller;

import healthcare.model.Prescription;

import java.util.ArrayList;
import java.util.List;

/*
 * Author: Benoydas Omanadas
 */

public class PrescriptionController {

    private final List<Prescription> prescriptions;

    public PrescriptionController() {
        prescriptions = new ArrayList<>();
    }

    public void addPrescription(Prescription prescription) {
        prescriptions.add(prescription);
    }

    public Prescription findPrescriptionById(String prescriptionId) {
        for (Prescription prescription : prescriptions) {
            if (prescription.getPrescriptionId().equals(prescriptionId)) {
                return prescription;
            }
        }
        return null;
    }

    public List<Prescription> getAllPrescriptions() {
        return prescriptions;
    }
}

