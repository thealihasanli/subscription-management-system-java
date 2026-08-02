package Project;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Vector;

public class Distributor {
	
    private static final Journal Journal = null;
	private static final Subscriber Subscriber = null;
	private Hashtable<String, Journal> journals;
    private Vector<Subscriber> subscribers;
    private List<Subscription> subscriptions = new ArrayList<>();
    

    public Distributor() {
        journals = new Hashtable<>();
        subscribers = new Vector<>();
    }
          
    public Hashtable<String, Journal> getJournals() {
		return journals;
	}

	public void setJournals(Hashtable<String, Journal> journals) {
		this.journals = journals;
	}

	public Vector<Subscriber> getSubscribers() {
		return subscribers;
	}

	public void setSubscribers(Vector<Subscriber> subscribers) {
		this.subscribers = subscribers;
	}


	

	public boolean addJournal(Journal journal) {
        String issn = journal.getIssn();
        if (!journals.containsKey(issn)) { // Check if the journal ISSN does not already exist
            journals.put(issn, journal);
            return true; // Successfully added the journal
        }
        return false; // Journal ISSN already exists, did not add the journal
    }

    public Journal searchJournal(String issn) {
        return journals.get(issn); // Returns null if the journal does not exist
    }

    public boolean addSubscriber(Subscriber subscriber) {
        // Iterate over the subscribers to check if the subscriber already exists
        for (Subscriber existingSubscriber : subscribers) {
            if (existingSubscriber.getName().equals(subscriber.getName())) {
                return false; // Subscriber with the same name already exists, do not add
            }
        }

        // No existing subscriber with the same name was found, add new subscriber
        subscribers.add(subscriber);
        return true; // Successfully added the subscriber
    }

    public Subscriber searchSubscriber(String name) {
        // Iterate over the subscribers to find the one with the given name
        for (Subscriber subscriber : subscribers) {
            if (subscriber.getName().equals(name)) {
                return subscriber; // Return the found subscriber
            }
        }
        return null; // No subscriber with the given name was found
    }

    public boolean addSubscription(String issn, Subscriber subscriber, Subscription subscription) {
        // Check if the journal exists
        Journal journal = journals.get(issn);
        if (journal == null) {
            return false; // Journal does not exist, cannot add subscription
        }
        
        // Check if the subscriber exists
        if (!subscribers.contains(subscriber)) {
            return false; // Subscriber does not exist, cannot add subscription
        }
        
        // Check if a subscription for this journal and subscriber already exists
        subscription.setCopies(subscription.getCopies() + 1);
        
        // Add new subscription if it does not exist
        //subscriber.getSubscriptions().add(subscription);
        return true; // New subscription added
    }
    
    public List<Subscription> getSubscriptions() {
        return subscriptions;
    }

    public Vector<Subscription> listAllSendingOrders(int month, int year) {
        Vector<Subscription> sendingOrders = new Vector<>();

        // Iterate through all subscribers
        for (Subscriber subscriber : subscribers) {
            // Iterate through all subscriptions of each subscriber
            for (Subscription subscription : subscriber.getSubscriptions()) {
                // Check if the subscription date range includes the month and year specified
                if (subscription.getDates().includes(month, year)) {
                    // Check if enough payment has been received (canSend method)
                    if (subscription.canSend(month)) {
                        sendingOrders.add(subscription);
                    }
                }
            }
        }

        return sendingOrders;
    }
    
    public Vector<Subscription> listSendingOrders(String issn, int month, int year) {
        Vector<Subscription> sendingOrders = new Vector<>();
        
        // Check if the journal exists
        Journal journal = journals.get(issn);
        if (journal == null) {
            return sendingOrders; // If the journal doesn't exist, return an empty list
        }

        // Iterate through all subscribers
        for (Subscriber subscriber : subscribers) {
            // Iterate through all subscriptions of each subscriber
            for (Subscription subscription : subscriber.getSubscriptions()) {
                // Check if the subscription is for the requested journal ISSN
                if (subscription.getJournal().getIssn().equals(issn)) {
                    // Check if the subscription date range includes the month and year specified
                    if (subscription.getDates().includes(month, year)) {
                        // Check if enough payment has been received (canSend method)
                        if (subscription.canSend(month)) {
                            sendingOrders.add(subscription);
                        }
                    }
                }
            }
        }
        
        return sendingOrders;
    }

    public Vector<Subscription> listIncompletePayments() {
        Vector<Subscription> incompletePaymentsList = new Vector<>();
        
        // Iterate through all subscribers
        for (Subscriber subscriber : subscribers) {
            // Iterate through all subscriptions of each subscriber
            for (Subscription subscription : subscriber.getSubscriptions()) {
                Journal journal = subscription.getJournal();
                PaymentInfo paymentInfo = subscription.getPaymentInfo();
                
                // Calculate the total cost for the subscription
                double totalCost = journal.getIssuePrice() * journal.getFrequency() * subscription.getCopies();
                
                // Apply discount if any
                totalCost *= (1 - paymentInfo.getDiscountRatio());

                // Check if the payment received is less than the total cost
                if (paymentInfo.getReceivedPayment() < totalCost) {
                    incompletePaymentsList.add(subscription);
                }
            }
        }

        return incompletePaymentsList;
    }


    public Vector<Subscription> listByName(String subscriberName) {
        Vector<Subscription> subscriptionsByName = new Vector<>();

        // Iterate over the subscribers to find the one with the given name
        for (Subscriber subscriber : subscribers) {
            if (subscriber.getName().equals(subscriberName)) {
                // If a match is found, add all the subscriptions of that subscriber to the list
                subscriptionsByName.addAll(subscriber.getSubscriptions());
                break; // Assuming names are unique, we can break after finding the subscriber
            }
        }

        return subscriptionsByName;
    }
    
    public Vector<Subscription> listByJournal(String issn) {
        Vector<Subscription> subscriptionsByJournal = new Vector<>();

        // Check if the journal exists
        if (!journals.containsKey(issn)) {
            return subscriptionsByJournal; // If the journal doesn't exist, return an empty list
        }

        // Iterate through all subscribers
        for (Subscriber subscriber : subscribers) {
            // Iterate through all subscriptions of each subscriber
            for (Subscription subscription : subscriber.getSubscriptions()) {
                // Check if the subscription is for the requested journal ISSN
                if (subscription.getJournal().getIssn().equals(issn)) {
                    // Add the subscription to the list
                    subscriptionsByJournal.add(subscription);
                }
            }
        }

        return subscriptionsByJournal;
    }

    public synchronized void saveState(String fileName) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(journals);
            out.writeObject(subscribers);
            // If there are other states to save, write them here
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public synchronized void loadState(String fileName) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            Object journalsObject = in.readObject();
            Object subscribersObject = in.readObject();

            if (journalsObject instanceof Hashtable<?, ?>) {
                journals = new Hashtable<>();
                ((Hashtable<?, ?>) journalsObject).forEach((key, value) -> {
                    if (key instanceof String && value instanceof Journal) {
                        journals.put((String) key, (Journal) value);
                    }
                });
            } else {
                throw new IllegalArgumentException("Invalid type for journalsObject.");
            }

            if (subscribersObject instanceof Vector<?>) {
                subscribers = new Vector<>();
                ((Vector<?>) subscribersObject).forEach(item -> {
                    if (item instanceof Subscriber) {
                        subscribers.add((Subscriber) item);
                    }
                });
            } else {
                throw new IllegalArgumentException("Invalid type for subscribersObject.");
            }
        } catch (IOException e) {
            e.printStackTrace();
            // Handle IO exceptions
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            // Handle missing class definitions
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            // Handle casting errors
        }
    }



    public void generateReport(String fileName, Date afterDate, int startYear, int endYear) {
        new Thread(() -> {
            // Your report generation logic here
            try {
                // Example: Write report to a text file
                try (FileWriter writer = new FileWriter(fileName)) {
                    writer.write("Report\n");
                    writer.write("=======\n");
                    
                    // 1. Subscriptions expiring after a given date
                    writer.write("Subscriptions Expiring After " + afterDate + ":\n");
                    for (Subscription subscription : getSubscriptionsExpiringAfter(afterDate)) {
                        writer.write(subscription.toString() + "\n");
                    }

                    // 2. Received annual payments in a given year range
                    writer.write("Annual Payments from " + startYear + " to " + endYear + ":\n");
                    double totalPayments = calculateTotalPaymentsInRange(startYear, endYear);
                    writer.write("Total Payments: " + totalPayments + "\n");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private Vector<Subscription> getSubscriptionsExpiringAfter(Date afterDate) {
        // Implement logic to get subscriptions expiring after the given date
        return new Vector<>(); // Placeholder return
    }

    private double calculateTotalPaymentsInRange(int startYear, int endYear) {
        // Implement logic to calculate total payments received in the year range
        return 0.0; // Placeholder return
    }
    
    public Journal findJournalByName(String name) {
        for (Journal journal : this.journals.values()) {
            if (journal.getName().equals(name)) {
                return journal;
            }
        }
        return null; // Eğer bulunamazsa null dön
    }

    // İsmi verilen aboneyi bulan metod
    public Subscriber findSubscriberByName(String name) {
        for (Subscriber subscriber : this.subscribers) {
            if (subscriber.getName().equals(name)) {
                return subscriber;
            }
        }
        return null; // Eğer bulunamazsa null dön
    }
    
    public Journal getJournal(String journalName) {
        return Journal;
    }

    public Subscriber getSubscriber(String subscriberName) {
    	return Subscriber;
    }
    
    public void addSubscription(Subscription subscription) {
        // Yeni aboneliği kaydet
    }

    public void Subscription(Date startDate, Date endDate, double amount, int copies, Journal journal, Subscriber subscriber) {
        // İlgili alanları ayarla
    }

}