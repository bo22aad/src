/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.controller;

import healthcare.model.Referral;
import healthcare.service.ReferralManager;

import java.util.List;

/*
 * Author: Benoydas Omanadas
 */

public class ReferralController {

    private final ReferralManager referralManager;

    public ReferralController() {
        this.referralManager = ReferralManager.getInstance();
    }

    public void createReferral(Referral referral) {
        referralManager.addReferral(referral);
    }

    public List<Referral> getAllReferrals() {
        return referralManager.getAllReferrals();
    }

    public void updateReferralStatus(String referralId, String status) {
        referralManager.updateReferralStatus(referralId, status);
    }
}
