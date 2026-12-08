package com.example.demo.entities;

import java.util.*;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.example.demo.entities.Account;

@Document(collection = "customers")
public class Customer {
	@Id
	private String id;
	private String name;
	List<Account> accounts;
	

	public Customer() {
		super();
		this.accounts = new ArrayList<>();
		// TODO Auto-generated constructor stub
	}
	
	public Customer(String id, String name) {
		this.id = id;
		this.name = name;
		this.accounts = new ArrayList<>();
	}
	
	public Customer(String id, String name, List<Account> accounts) {
		this.id = id;
		this.name = name;
		this.accounts = accounts;
		
	}

	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public List<Account> getAccounts() {
		return accounts;
	}
	
	public void setAccounts(List<Account> accounts) {
		this.accounts = accounts;
	}
	
	

	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", accounts=" + accounts + "]";
	}
	
	

	
	
	


}