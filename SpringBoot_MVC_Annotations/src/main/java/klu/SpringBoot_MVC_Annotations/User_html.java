package klu.SpringBoot_MVC_Annotations;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;

@Controller
//@RestController    //commented not to print index in the browser.It is not used for html file.
public class User_html {
	
	@GetMapping("/html")
	public String gethtml() {
		return "index";  //html file name
	}

}
