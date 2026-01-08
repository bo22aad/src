/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/*
 * Author: Benoydas Omanadas
 */

public class Referral {

    private String referralId;
    private String dateReferred;
    private String reason;
    private String status;

    public Referral(String referralId, String dateReferred,
                    String reason, String status) {
        this.referralId = referralId;
        this.dateReferred = dateReferred;
        this.reason = reason;
        this.status = status;
    }

    public String getReferralId() {
        return referralId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
