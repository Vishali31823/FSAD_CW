 package klu.SpringBoot_MVC_Annotations;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller   //to create an end points
@ResponseBody
@RequestMapping("/controller")  //to run this we need to include into  browser search line eg : localhost:1823/controller/d3
public class User {
	
	@GetMapping("/welcome")
	//@ResponseBody
	public String display(){
		return "Welcome Controller";
		
	}
	@GetMapping("/d1")
	//@ResponseBody
	public String display1() {
		return "Controller from display1 method";
	}
	@GetMapping("/d2")
	//@ResponseBody
	public String display2() {
		return "Controller from display2 method";
	}
	
	@GetMapping("/d3")
	public int display3() {
		return 4;
	}
	
	//parameters are used to change values easily without changing the return values every time . 
	
	// with parameter name -> we use annotation @RequestParam ,used to create or pass with parameter name.
	
	//http://localhost:1823/controller/d9?id=27
	
	@GetMapping("/d9")
	public int display9( @RequestParam("id") int uid) {  //here id in @RequestParam("id") is global variable ,uid will take the data from id ,uid is local variable
		  return uid;
	}    
	
	//addition 
	
	//http://localhost:1823/controller/d11?i=2&j=3
	
	@GetMapping("/d11")
	public int display11( @RequestParam("i") int a,@RequestParam("j") int b) {  
		  return a+b ;
	} 
	
	//printing name
	
	//http://localhost:1823/controller/d12?n=vishali
	
	@GetMapping("/d12")
	public String display12( @RequestParam("n") String name) {  
		  return name ;
	}  
	
	//without parameter name ->@PathVariable help us to create or pass the value without parameter name.
	
	//http://localhost:1823/controller/d10/1004

	
	@GetMapping("/d10/{eid}")
	public int display10(@PathVariable("eid") int uid1) {  
		return uid1;
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@GetMapping("d4")
	//@ResponseBody
	public String display4() {
		return "Controller from display4 method";
	}
	
	@GetMapping(value="/d5")
	//@ResponseBody
	public String display5() {
		return "Controller from display5 method";
	}
	
	@GetMapping(path="/d6")
	//@ResponseBody
	public String display6() {
		return "Controller from display6 method";
	}


}
