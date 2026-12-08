package com.example.demo.entities;

import java.util.*;
public class Account {
	
	private int id;
	private String type;
	private double balance;
	private List<Transaction> transactions = new ArrayList<>();

	public Account() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Account(int id, String type, double balance) {
		this.id = id;
		this.type = type;
		this.balance = balance;
	}


	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public String getType() {
		return type;
	}
	
	public void setType(String type) {
		this.type = type;
	}
	

	public double getBalance() {
		return balance;
	}
	
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public List<Transaction> getTransactions() {
	    return transactions;
	}
	
	public void addTransaction(Transaction transaction) {
	    transactions.add(transaction);
	}
	
	public double getTotalIncome() {
	    double total = 0;

	    for (Transaction t : transactions) {
	        if (t.getType() == TransactionType.INCOME) {
	            total += t.getAmount();
	        }
	    }

	    return total;
	}
	
	public double getTotalExpenses() {
	    double total = 0;

	    for (Transaction t : transactions) {
	        if (t.getType() == TransactionType.EXPENSE) {
	            total += t.getAmount();
	        }
	    }

	    return total;
	}
	
	public double getExpensesByCategory(String category) {

	    double total = 0;

	    for (Transaction t : transactions) {

	        if (t.getType() == TransactionType.EXPENSE
	                && category.equalsIgnoreCase(t.getCategory())) {

	            total += t.getAmount();

	        }

	    }

	    return total;
	}
	public double calculateCurrentBalance() {
	    return balance + getTotalIncome() - getTotalExpenses();
	}
	
	public void displayUnnecessaryExpenses() {

	    for (Transaction t : transactions) {

	        if (t.getType() == TransactionType.EXPENSE
	                && !t.isNecessary()) {

	            System.out.println(
	                "Warning: " + t.getCategory()
	                + " expense of $" + t.getAmount()
	                + " is not necessary or critical for living."
	            );
	        }
	    }
	}
	

}
