/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/*
 * Author: Benoydas Omanadas
 */

public class Appointment {

    private String appointmentId;
    private String dateTime;
    private String status;

    public Appointment(String appointmentId, String dateTime, String status) {
        this.appointmentId = appointmentId;
        this.dateTime = dateTime;
        this.status = status;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getDateTime() {
        return dateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
