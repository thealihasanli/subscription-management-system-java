package Project;

import java.util.Date;

class Subscription {
	
    private DateInfo dates;
    private PaymentInfo payment;
    private int copies;
    private Journal journal;
    private Subscriber subscriber;
    private Date startDate;
    private Date endDate;
    private double amount;

    public Subscription(DateInfo dates, PaymentInfo payment, int copies, Journal journal, Subscriber subscriber) {
		super();
		this.dates = dates;
		this.payment = payment;
		this.copies = copies;
		this.journal = journal;
		this.subscriber = subscriber;
	}
    
    

	public Date getStartDate() {
		return startDate;
	}



	public Date getEndDate() {
		return endDate;
	}



	public double getAmount() {
		return amount;
	}



	public Subscription(Date startDate, Date endDate, double amount, int copies2, Journal selectedJournal,
			Subscriber selectedSubscriber) {
		
	}

	public Subscription(String subscriberName, Journal journal, int copies) {
	    // ... class constructor implementation
	}


	// Accepts payment for the subscription
    public void acceptPayment(double amount) {
        // Check if the amount is greater than 0
        if (amount > 0) {
            // Call increasePayment on the payment object to update the payment received
            this.payment.increasePayment(amount);
        } else {
            // Handle the case where the payment amount is not valid
            throw new IllegalArgumentException("Payment amount must be positive.");
        }
    }

    // Determines if the journal can be sent for the given issue month
    public boolean canSend(int issueMonth) {
        // Calculate the cost of a single issue after discount
        double issueCostAfterDiscount = journal.getIssuePrice() * (1 - payment.getDiscountRatio());
        
        // Determine the number of issues due from the subscription start until the issueMonth
        int issuesDue = dates.calculateIssuesDue(issueMonth);
        
        // Calculate the total cost for all copies and all issues due
        double totalCostDue = issuesDue * copies * issueCostAfterDiscount;
        
        // Check if the received payment so far covers the total cost due
        return payment.getEffectivePayment() >= totalCostDue;
    }


    public PaymentInfo getPaymentInfo() {
        return this.payment;
    }
    
    // Getters and setters for each of the properties

    public DateInfo getDates() {
        return dates;
    }

    public void setDates(DateInfo dates) {
        this.dates = dates;
    }

    public PaymentInfo getPayment() {
        return payment;
    }

    public void setPayment(PaymentInfo payment) {
        this.payment = payment;
    }

    public int getCopies() {
        return copies;
    }

    public void setCopies(int copies) {
        this.copies = copies;
    }

    public Journal getJournal() {
        return journal;
    }

    public void setJournal(Journal journal) {
        this.journal = journal;
    }

    public Subscriber getSubscriber() {
        return subscriber;
    }

    public void setSubscriber(Subscriber subscriber) {
        this.subscriber = subscriber;
    }

    
    
    
}