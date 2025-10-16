package com.example.SpringDataRestEx.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.example.SpringDataRestEx.model.User;

@RepositoryRestResource
public interface UserRepo extends JpaRepository<User, Long>{

}
