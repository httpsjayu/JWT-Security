package in.jay.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.jay.entity.Customer;
import in.jay.repo.CustomerRepo;
import in.jay.service.JWTService;

@RestController
@RequestMapping("/api")
public class CustomerRestController {
	
	@Autowired
	private JWTService jwtService;
	
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private CustomerRepo custRepo;
	
	@Autowired
	private PasswordEncoder pwdEncoder;
	
	@PostMapping("/welcome")
	public String getWelcomeMsg() {
		return "Welocome to SpringBoot";
	}
	
	@PostMapping("/register")
	public String registerCustomer(@RequestBody Customer c) {
		
		String  encodedPwd = pwdEncoder.encode(c.getPassword());
		c.setPassword(encodedPwd);
		custRepo.save(c);	
		return "Customer Registered";
		
	}
	
	@PostMapping("/login")
	public ResponseEntity <String> login(@RequestBody Customer c){
		
		UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken (c.getUname(),c.getPassword());
		
		try {
			
			Authentication authenticate = authManager.authenticate(token);
			if(authenticate.isAuthenticated()) {
				String jwtToken = jwtService.generateToken(c.getUname());
				return new ResponseEntity <>(jwtToken,HttpStatus.OK);
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return new ResponseEntity <String>("Invalid Credientials",HttpStatus.BAD_REQUEST);
	
	
	
	}

}
