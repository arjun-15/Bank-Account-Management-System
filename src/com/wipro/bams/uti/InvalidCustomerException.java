package com.wipro.bams.uti;

public class InvalidCustomerException extends Exception{
	
	@Override 
	public String toString() {
		return "Invalid Customer ID";
	}

}
