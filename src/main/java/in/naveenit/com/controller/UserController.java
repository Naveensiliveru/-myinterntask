package in.naveenit.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import in.naveenit.com.entity.User;
import in.naveenit.com.repo.UserRepository;

public class UserController {
         
	@Autowired
	 private  UserRepository userrepository;
	
	
	 
	 @PostMapping("/login")
	  public ResponseEntity  login(@RequestBody   User user){
		
		    User dbuser = userrepository.findByUsername(user.getUsername()). orElseThrow(()-> new RuntimeException("Invalid valid credentials"));
			return null;
	 }
	 

	  
	  
	

}
