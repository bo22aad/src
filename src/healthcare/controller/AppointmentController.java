/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.controller;

import healthcare.model.Appointment;

import java.util.ArrayList;
import java.util.List;

/*
 * Author: Benoydas Omanadas
 */

public class AppointmentController {

    private final List<Appointment> appointments;

    public AppointmentController() {
        appointments = new ArrayList<>();
    }

    public void scheduleAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    public void cancelAppointment(String appointmentId) {
        for (Appointment appointment : appointments) {
            if (appointment.getAppointmentId().equals(appointmentId)) {
                appointment.setStatus("Cancelled");
                break;
            }
        }
    }

    public List<Appointment> getAllAppointments() {
        return appointments;
    }
}
