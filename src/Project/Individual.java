package Project;

import java.util.Vector;

class Individual extends Subscriber {
	
	private static final long serialVersionUID = 1L;
	private String creditCardNr;
    private int expireMonth;
    private int expireYear;
    private int CCV;
    
    public Individual(String name, String address, Vector<Subscription> subscriptions, String creditCardNr,
			int expireMonth, int expireYear, int cCV) {
		super(name, address, subscriptions);
		this.creditCardNr = creditCardNr;
		this.expireMonth = expireMonth;
		this.expireYear = expireYear;
		CCV = cCV;
	}

	@Override
    public String getBillingInformation() {
        // Mask the credit card number for security, showing only the last 4 digits
        String maskedCardNumber = "XXXX-XXXX-XXXX-" + creditCardNr.substring(creditCardNr.length() - 4);
        return "Name: " + getName() + ", Credit Card: " + maskedCardNumber + ", Expiry: " +
               String.format("%02d/%04d", expireMonth, expireYear);
    }

	public String getCreditCardNr() {
		return creditCardNr;
	}

	public void setCreditCardNr(String creditCardNr) {
		this.creditCardNr = creditCardNr;
	}

	public int getExpireMonth() {
		return expireMonth;
	}

	public void setExpireMonth(int expireMonth) {
		this.expireMonth = expireMonth;
	}

	public int getExpireYear() {
		return expireYear;
	}

	public void setExpireYear(int expireYear) {
		this.expireYear = expireYear;
	}

	public int getCCV() {
		return CCV;
	}

	public void setCCV(int cCV) {
		CCV = cCV;
	}
        
}

