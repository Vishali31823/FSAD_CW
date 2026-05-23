package klu.SpringBoot_MVC_Annotations;


import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class Customer_Controller {
	
	@GetMapping("/customer")   //End points are used to call the controller method ,End points are created using @GetMapping annotation
	
	
	//retrieve customer details
	
	public Customer getcustomer() {  //use class name instead of datatype
		Customer c = new Customer("Vishali","VZM");  //these values are received by customer object
		return c;       //object will return the values 
		
	}
	
	
	

}
