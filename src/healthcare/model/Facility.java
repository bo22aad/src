/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/*
 * Author: Benoydas Omanadas
 */

public class Facility {

    private String facilityId;
    private String facilityName;
    private String facilityType;
    private int capacity;

    public Facility(String facilityId, String facilityName,
                    String facilityType, int capacity) {
        this.facilityId = facilityId;
        this.facilityName = facilityName;
        this.facilityType = facilityType;
        this.capacity = capacity;
    }

    public String getFacilityId() {
        return facilityId;
    }

    public String getFacilityName() {
        return facilityName;
    }

    public String getFacilityType() {
        return facilityType;
    }

    public int getCapacity() {
        return capacity;
    }
}
