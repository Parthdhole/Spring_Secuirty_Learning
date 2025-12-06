package com.tcs.mvc;

import java.security.KeyStore.Entry;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringController {
	
	
	@Autowired
	private SpringService service; 
	
	@PostMapping("/send")
	public String sendData(@RequestBody SpringEnitity enitity) {
		service.saveData(enitity);
		return "Data added successfully";
		
		

	}
	
	
	@GetMapping("/get/{id}")
	public Optional<SpringEnitity> getdata(@PathVariable Long id) {
		
		return service.getAllData(id);
		
	}
	
	
	

}
