package klu.SpringBoot_MVC_Annotations;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller
//@ResponseBody
@RestController  //controller+ResponseBody
@RequestMapping("/restcontroller")
public class User_restcontroller {
	
	
	@GetMapping("/d7")  //creation of end points
	public String display7() {
		return "Rest Controller from display7 method";
	}
	
	@GetMapping("/d8")
	public String display8() {
		return "Rest Controller from display8 method";
	}


}
