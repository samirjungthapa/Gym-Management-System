/**
 * Represents a Regular gym member with tiered plan pricing and upgrade eligibility.
 * Regular members earn 5 loyalty points per attendance session.
 */
public class RegularMember extends GymMember {
    private final int attendanceLimit = 30;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;

    public RegularMember(int id, String name, String location, String phone, String email, 
                        String gender, String DOB, String membershipStartDate, String referralSource) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.referralSource = referralSource;
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500.0;
        this.removalReason = "";
    }

    public int getAttendanceLimit() { return attendanceLimit; }
    public boolean isEligibleForUpgrade() { return isEligibleForUpgrade; }
    public String getRemovalReason() { return removalReason; }
    public String getReferralSource() { return referralSource; }
    public String getPlan() { return plan; }
    public double getPrice() { return price; }

    @Override
    public void markAttendance() {
        if (activeStatus) {
            attendance++;
            loyaltyPoints += 5.0;
            if (attendance >= attendanceLimit) {
                isEligibleForUpgrade = true;
            }
        }
    }

    public double getPlanPrice(String plan) {
        switch (plan.toLowerCase()) {
            case "basic": return 6500.0;
            case "standard": return 12500.0;
            case "deluxe": return 18500.0;
            default: return -1;
        }
    }

    /**
     * Upgrades the member's plan if they are eligible (30+ attendances).
     * @param newPlan The target plan: "basic", "standard", or "deluxe"
     * @return A message indicating the result of the upgrade attempt
     */
    public String upgradePlan(String newPlan) {
        if (!isEligibleForUpgrade) {
            return "Not eligible for upgrade.";
        }
        if (plan.equalsIgnoreCase(newPlan)) {
            return "Already subscribed to " + newPlan + " plan.";
        }
        double newPrice = getPlanPrice(newPlan);
        if (newPrice == -1) {
            return "Invalid plan selected.";
        }
        plan = newPlan;
        price = newPrice;
        return "Plan upgraded to " + newPlan + " successfully.";
    }

    /**
     * Reverts a Regular member's data to default state and records the removal reason.
     * @param reason The reason for reverting/removing the member
     */
    public void revertRegularMember(String reason) {
        resetMember();
        isEligibleForUpgrade = false;
        plan = "basic";
        price = 6500.0;
        removalReason = reason;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}