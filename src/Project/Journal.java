package Project;

import java.io.Serializable;
import java.util.Vector;

class Journal implements Serializable{

   private static final long serialVersionUID = 1L; 
   private final String name;
   private final String issn;
   private final int frequency;
   private double issuePrice;
   private Vector<Subscription> subscriptions;

   public Journal(String name, String issn, int frequency, double issuePrice) {
       this.name = name;
       this.issn = issn;
       this.frequency = frequency;
       this.issuePrice = issuePrice;
       this.subscriptions = new Vector<>();
   }

   // Adds a subscription to the journal
   public void addSubscription(Subscription newSubscription) {
	    // Check if a subscription for the same subscriber and journal already exists
	    for (Subscription subscription : subscriptions) {
	        if (subscription.getSubscriber().equals(newSubscription.getSubscriber()) &&
	            subscription.getJournal().equals(this)) {
	            // If found, increase the copies and return
	            subscription.setCopies(subscription.getCopies() + 1);
	            return;
	        }
	    }

	    // If no existing subscription is found, add the new one
	    subscriptions.add(newSubscription);
	}
   
   
public double getIssuePrice() {
	return issuePrice;
}

public void setIssuePrice(double issuePrice) {
	this.issuePrice = issuePrice;
}



public Vector<Subscription> getSubscriptions() {
	return subscriptions;
}

public void setSubscriptions(Vector<Subscription> subscriptions) {
	this.subscriptions = subscriptions;
}

public String getName() {
	return name;
}

public String getIssn() {
	return issn;
}

public int getFrequency() {
	return frequency;
}

@Override
public String toString() {
	return "Journal [name=" + name + ", issn=" + issn + ", frequency=" + frequency + ", issuePrice=" + issuePrice
			+ ", subscriptions=" + subscriptions + "]";
}


 
}