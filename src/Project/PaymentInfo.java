package Project;

public class PaymentInfo {

    private final double discountRatio;
    private double receivedPayment;

    public PaymentInfo() {
        this.discountRatio = 0;
        this.receivedPayment = 0.0;
    }
    
    public void increasePayment(double amount) {
        // Check if the amount is positive
        if (amount <= 0) {
            // Log an error, throw an exception, or handle the error as per business requirements
            throw new IllegalArgumentException("Payment amount must be positive.");
        } else {
            // Add the payment amount to the received payment
            receivedPayment += amount;
            // Log the payment increase - for a real system, this might be a call to a logging framework
            System.out.println("Payment increased by: $" + amount + ". Total received: $" + receivedPayment);
            
            // If there is a discount ratio, apply it and show the effective payment after discount
            if (discountRatio > 0) {
                double discountAmount = amount * discountRatio;
                double effectivePayment = amount - discountAmount;
                receivedPayment -= discountAmount; // Apply discount to the received payment
                // Log the discount application
                System.out.println("Discount applied: $" + discountAmount + ". Effective payment: $" + effectivePayment);
            }
        }
    }

	public double getDiscountRatio() {
		return discountRatio;
	}

	public double getReceivedPayment() {
		return receivedPayment;
	}

	 public double getEffectivePayment() {
	        // Calculate the discount amount
	        double discountAmount = receivedPayment * discountRatio;
	        
	        // Subtract the discount from the received payment to get the effective payment
	        return receivedPayment - discountAmount;
	    }
	
}
