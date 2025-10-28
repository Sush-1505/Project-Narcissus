package com.BDD_HRM.stepdefinations;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class parameterisation {

	@Given("I have list of fruits:")
	public void fruitList(List <String>fruits) {
		//System.out.println("Fruits list");
		
		for(String fruit:fruits) {
			System.out.println(fruit);
		}
	}
	
	@Given("I have list of fruits with quantity:")
	public void fruitListQuantity(Map<String ,Integer>fruits) {
		
		for(Entry entry:fruits.entrySet()) {
			System.out.println(entry.getKey()+" : "+entry.getValue());
		}
		
	}
	
	
}
