/**
 * Represents a Premium gym member with a fixed charge, personal trainer support,
 * and a 10% discount awarded upon completing full payment.
 * Premium members earn 10 loyalty points per attendance session.
 */
public class PremiumMember extends GymMember {
    private final double premiumCharge = 50000.0;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;

    public PremiumMember(int id, String name, String location, String phone, String email, 
                        String gender, String DOB, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
        this.paidAmount = 0.0;
        this.isFullPayment = false;
        this.discountAmount = 0.0;
    }

    public double getPremiumCharge() { return premiumCharge; }
    public String getPersonalTrainer() { return personalTrainer; }
    public boolean isFullPayment() { return isFullPayment; }
    public double getPaidAmount() { return paidAmount; }
    public double getDiscountAmount() { return discountAmount; }

    @Override
    public void markAttendance() {
        if (activeStatus) {
            attendance++;
            loyaltyPoints += 10.0;
        }
    }

    /**
     * Records a payment towards the premium charge.
     * @param amount The amount being paid
     * @return A status message showing remaining balance or completion
     */
    public String payDueAmount(double amount) {
        if (isFullPayment) {
            return "Payment already completed.";
        }
        paidAmount += amount;
        if (paidAmount > premiumCharge) {
            double excess = paidAmount - premiumCharge;
            paidAmount = premiumCharge;
            return "Excess payment of " + excess + ". Adjusted to full payment.";
        }
        double remainingAmount = premiumCharge - paidAmount;
        isFullPayment = (paidAmount == premiumCharge);
        return "Payment of " + amount + " successful. Remaining amount: " + remainingAmount;
    }

    /**
     * Calculates a 10% discount if full payment has been completed.
     * @return A message indicating whether a discount was applied
     */
    public String calculateDiscount() {
        if (isFullPayment) {
            discountAmount = premiumCharge * 0.10;
            return "Discount of " + discountAmount + " applied.";
        }
        discountAmount = 0.0;
        return "No discount applied. Payment not full.";
    }

    public void revertPremiumMember() {
        resetMember();
        personalTrainer = "";
        isFullPayment = false;
        paidAmount = 0.0;
        discountAmount = 0.0;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Full Payment Status: " + isFullPayment);
        System.out.println("Remaining Amount: " + (premiumCharge - paidAmount));
        if (isFullPayment) {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }
}