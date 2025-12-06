package com.tcs.mvc;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class SpringService implements UserDetailsService  {

	 @Autowired
	  private  SpringReposioty reposioty;
	public void saveData(SpringEnitity enitity) {
		 reposioty.save(enitity);
		
		
		// TODO Auto-generated method stub
		
	}
	public Optional<SpringEnitity> getAllData(Long id ) {
		
		return reposioty.findById(id);
		
	}
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		User  user =reposioty.findByUsername(username);
		if(user==null) {
			System.out.println("User Not Found");
			throw new UsernameNotFoundException("user name not found");
		}
		
		return new UserPrincipal(user) ;
	}
	

}
