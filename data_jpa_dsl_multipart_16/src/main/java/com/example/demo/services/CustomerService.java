package com.example.demo.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.example.demo.entity.Customer;
import com.example.demo.exceptions.ElementNotFoundException;
import com.example.demo.ifaces.CustomerRepository;
import com.example.demo.model.CustomerDetails;
import com.example.demo.model.ErrorInfo;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CustomerService {
	
	
	private final CustomerRepository repo;
	
	
	

	public Customer save(Customer customer) {

		return this.repo.save(customer);
		 
	}
	

	@Cacheable(value = "customerById",key = "#id")
	public Customer findById(Long id) throws ElementNotFoundException {
		
		return this.repo.findById(id)
				.orElseThrow(()-> new ElementNotFoundException(id));
	}
	public List<Customer> findAll() {

		return this.repo.findAll();
		
	}
	
	@CachePut(value = "customerById",key = "#id")

	public int  updateEmail(String revisedMail,long id){
		
		return this.repo.updateEmailById(revisedMail, id);
	}
	
	
	public Customer findByCustomerName(String name) {
		
		return this.repo.findByCustomerName(name);
	}

	
	public List<CustomerDetails> fetchDetails(){
		
		return this.repo.fetchCustomerDetails();
	}
	

	@CacheEvict(value = "customerById",key = "#id")
	public void removeCustomer(Long id) throws ElementNotFoundException {
		
		if(!this.repo.existsById(id)) {
			throw new ElementNotFoundException(id);
		}
		this.repo.deleteById(id);

	}


	public Customer update(Customer entity) {
		return this.save(entity);
	}
}









