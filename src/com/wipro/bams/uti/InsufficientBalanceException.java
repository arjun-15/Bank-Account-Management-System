package com.wipro.bams.uti;

public class InsufficientBalanceException extends Exception{
	@Override
	public String toString() {
		return "Insufficient Balance";
	}

}
