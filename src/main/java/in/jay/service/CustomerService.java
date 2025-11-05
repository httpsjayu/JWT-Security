package in.jay.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import in.jay.entity.Customer;
import in.jay.repo.CustomerRepo;

@Service
public class CustomerService implements UserDetailsService{
	
	@Autowired
	private CustomerRepo custRepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	
		Customer customer = custRepo.findByUname(username);
		
		return new User(customer.getUname(),customer.getPassword(),Collections.emptyList());
	}
	
	

}
