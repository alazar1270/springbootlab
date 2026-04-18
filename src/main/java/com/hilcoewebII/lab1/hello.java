package com.hilcoewebII.lab1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hello {
	@GetMapping("/selam")
	public String selam() {
		return "Hi there, how are uiiiiiiiiiiiii?";
		
	}
	

}
