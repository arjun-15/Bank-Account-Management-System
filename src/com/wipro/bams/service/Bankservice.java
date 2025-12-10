package com.wipro.bams.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.UUID;

import com.wipro.bams.entity.Account;
import com.wipro.bams.entity.Customer;
import com.wipro.bams.entity.Transaction;
import com.wipro.bams.uti.InsufficientBalanceException;
import com.wipro.bams.uti.InvalidCustomerException;
import com.wipro.bams.uti.TransactionException;


public class Bankservice {
	private  ArrayList<Customer> customer; 
			private ArrayList<Account>account;
				private ArrayList<Transaction>transaction;
				
				
				
				public Bankservice(ArrayList<Customer> customer, ArrayList<Account> account,
						ArrayList<Transaction> transaction) {
					super();
					this.customer = customer;
					this.account = account;
					this.transaction = transaction;
				}
 


				public boolean validateCustomer(String customerId)throws InvalidCustomerException{
					for(Customer c: customer) {
						if(c.getCustomerId() .equalsIgnoreCase(customerId));
						return true;
					}
					throw new InvalidCustomerException();
					
				}
				public Account getAccount(String accountId) {
					for(Account a:account) {
						if(a.getAccountId().equalsIgnoreCase(accountId))
						 return a;
					}
					return null;
					
				}
				

			    public Transaction deposit(String accountId, double amount) throws TransactionException {
			        if (amount <= 0)
			            throw new TransactionException();

			        Account acc = getAccount(accountId);
			        if (acc == null)
			            throw new TransactionException();

			        acc.setBalance(acc.getBalance() + amount);

			        Transaction t = new Transaction(UUID.randomUUID().toString(), accountId, "DEPOSIT", amount,
			                new SimpleDateFormat("dd-MM-yyyy HH:mm").format(new Date()));
			        transaction.add(t);
			        return t;
			    }

			    public Transaction withdraw(String accountId, double amount)
			            throws InsufficientBalanceException, TransactionException {

			        if (amount <= 0)
			            throw new TransactionException();

			        Account acc = getAccount(accountId);
			        if (acc == null)
			            throw new TransactionException();

			        if (acc.getBalance() < amount)
			            throw new InsufficientBalanceException();

			        acc.setBalance(acc.getBalance() - amount);

			        Transaction t = new Transaction(UUID.randomUUID().toString(), accountId, "WITHDRAWAL", amount,
			                new SimpleDateFormat("dd-MM-yyyy HH:mm").format(new Date()));
			        transaction.add(t);
			        return t;
			    }
				public void printTransactionHistory(String accountId) {
					boolean found=false;
					for(Transaction t: transaction) {
						if(t.getAccountId().equalsIgnoreCase(accountId)) {
							found=true;
							System.out.println("Transaction id:"+t.getTransactionId());
							System.out.println("Account id:"+t.getAccountId());
							System.out.println("Transaction type: "+t.getTransactionType());
							System.out.println("Amount: "+t.getAmount() );
							System.out.println("date: "+t.getDate());
						}
						
					}
					if(!found) {
						System.out.println("No Transaction Found In This Account");
						
					}
					
				}
				
}