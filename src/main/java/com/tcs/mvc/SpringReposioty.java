package com.tcs.mvc;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringReposioty extends JpaRepository<SpringEnitity, Long> {

	User findByUsername(String username);


}
