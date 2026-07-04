package com.apacheIgnite.demo;

public class Subscriber {
private int customerId;
private int dataUsage;	
private int smsUsage;
private int callUsage;
 
public Subscriber() {}

public Subscriber(int customerId, int dataUsage, int smsUsage, int callUsage) {
	this.customerId = customerId;
	this.dataUsage = dataUsage;
	this.smsUsage = smsUsage;
	this.callUsage = callUsage;
}

public int getCustomerId() {
	return customerId;
}

@Override
public String toString() {
	return "Subscriber [customerId=" + customerId + ", dataUsage=" + dataUsage + ", smsUsage=" + smsUsage
			+ ", callUsage=" + callUsage + "]";
}

public void setCustomerId(int customerId) {
	this.customerId = customerId;
}

public int getDataUsage() {
	return dataUsage;
}

public void setDataUsage(int dataUsage) {
	this.dataUsage = dataUsage;
}

public int getSmsUsage() {
	return smsUsage;
}

public void setSmsUsage(int smsUsage) {
	this.smsUsage = smsUsage;
}

public int getCallUsage() {
	return callUsage;
}

public void setCallUsage(int callUsage) {
	this.callUsage = callUsage;
}



}
