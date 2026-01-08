package healthcare.service;

import healthcare.model.Referral;

import java.util.ArrayList;
import java.util.List;

/*
 * Author: Benoydas Omanadas
 * Singleton class responsible for managing referrals
 */

public class ReferralManager {

    private static ReferralManager instance;
    private final List<Referral> referrals;

    private ReferralManager() {
        referrals = new ArrayList<>();
    }

    public static synchronized ReferralManager getInstance() {
        if (instance == null) {
            instance = new ReferralManager();
        }
        return instance;
    }

    public void addReferral(Referral referral) {
        if (!referrals.contains(referral)) {
            referrals.add(referral);
        }
    }

    public List<Referral> getAllReferrals() {
        return referrals;
    }

    public void updateReferralStatus(String referralId, String newStatus) {
        for (Referral referral : referrals) {
            if (referral.getReferralId().equals(referralId)) {
                referral.setStatus(newStatus);
                break;
            }
        }
    }

    public String generateReferralText(Referral referral) {
        return "Referral ID: " + referral.getReferralId() + "\n"
             + "Status: " + referral.getStatus() + "\n"
             + "------------------------------------\n";
    }
}
