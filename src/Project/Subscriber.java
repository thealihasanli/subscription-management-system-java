package Project;

import java.io.Serializable;
import java.util.Vector;

public abstract class Subscriber implements Serializable{
	
	private static final long serialVersionUID = 1L; // Sürüm kimliği eklenir
    private String name;
    private String address;
    private Vector<Subscription> subscriptions;
	
    public Subscriber(String name, String address, Vector<Subscription> subscriptions) {
		super();
		this.name = name;
		this.address = address;
		this.subscriptions = subscriptions;
	}
	
	 public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	
	public Vector<Subscription> getSubscriptions() {
		return subscriptions;
	}

	public void setSubscriptions(Vector<Subscription> subscriptions) {
		this.subscriptions = subscriptions;
	}

	public abstract String getBillingInformation();



}
