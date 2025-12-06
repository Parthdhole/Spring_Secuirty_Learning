package com.tcs.mvc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import jakarta.security.auth.message.callback.PrivateKeyCallback.Request;

@Configuration
@EnableWebSecurity
public class Springconfig {

	@Autowired
	 private UserDetailsService  detailsService;
	
    private final SpringReposioty springReposioty;


    Springconfig(SpringReposioty springReposioty) {
        this.springReposioty = springReposioty;
    }
	
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		
		
		http
		.csrf(Cusomizer->Cusomizer.disable())
		.authorizeHttpRequests(Request->Request.anyRequest().authenticated())
//		.formLogin(Customizer.withDefaults())
		.httpBasic(Customizer.withDefaults())
		.sessionManagement(seesion->seesion.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		return http.build();
		
		
		
		
	}
//	@Bean
//	public UserDetailsService detailsService() {
//		
//		
//		
//		 UserDetails user1=User
//				 .withDefaultPasswordEncoder()
//				 .username("parth")
//				 .password("parth@983480")
//				 .roles("USER")
//				 .build();
//		
//		 UserDetails user2=User
//				 .withDefaultPasswordEncoder()
//				 .username("om")
//				 .password("om@983480")
//				 .roles("ADMIN")
//				 .build();
//		return new InMemoryUserDetailsManager(user1,user2);
//		
//		
//		
//	}
//	
	@Bean
	public AuthenticationProvider authenticationProvider() {
	    DaoAuthenticationProvider provider = new DaoAuthenticationProvider(detailsService);
	    provider.setUserDetailsService(detailsService);	  
	    provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
	    return provider;
	}
	

}
