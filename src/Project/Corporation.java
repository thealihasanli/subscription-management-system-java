package Project;

import java.util.Vector;

class Corporation extends Subscriber {
	
 private static final long serialVersionUID = 1L;
 private String bankCode;
 private String bankName;
 private int issueDay;
 private int issueMonth;
 private int issueYear;
 private int accountNumber;
 
 public Corporation(String name, String address, Vector<Subscription> subscriptions, String bankCode, String bankName,
		int issueDay, int issueMonth, int issueYear, int accountNumber) {
	super(name, address, subscriptions);
	this.bankCode = bankCode;
	this.bankName = bankName;
	this.issueDay = issueDay;
	this.issueMonth = issueMonth;
	this.issueYear = issueYear;
	this.accountNumber = accountNumber;
}

// Implementation of abstract method
 @Override
 public String getBillingInformation() {
     // Format the billing information into a readable String
     return "Corporation Name: " + this.getName() +
            "\nBank Name: " + this.bankName +
            "\nBank Code: " + this.bankCode +
            "\nAccount Number: " + this.accountNumber +
            "\nBilling Date: " + String.format("%02d/%02d/%d", this.issueDay, this.issueMonth, this.issueYear);
 
 }

public String getBankCode() {
	return bankCode;
}

public void setBankCode(String bankCode) {
	this.bankCode = bankCode;
}

public String getBankName() {
	return bankName;
}

public void setBankName(String bankName) {
	this.bankName = bankName;
}

public int getIssueDay() {
	return issueDay;
}

public void setIssueDay(int issueDay) {
	this.issueDay = issueDay;
}

public int getIssueMonth() {
	return issueMonth;
}

public void setIssueMonth(int issueMonth) {
	this.issueMonth = issueMonth;
}

public int getIssueYear() {
	return issueYear;
}

public void setIssueYear(int issueYear) {
	this.issueYear = issueYear;
}

public int getAccountNumber() {
	return accountNumber;
}

public void setAccountNumber(int accountNumber) {
	this.accountNumber = accountNumber;
}
 
 
}