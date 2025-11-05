package in.jay.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.jay.entity.Customer;

@Repository
public interface CustomerRepo extends JpaRepository <Customer,Integer>{
	
	public Customer findByUname(String uname);

}
