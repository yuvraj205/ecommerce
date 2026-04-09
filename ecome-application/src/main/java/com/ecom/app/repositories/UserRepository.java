package com.ecom.app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecom.app.models.User;


@Repository
public interface UserRepository extends JpaRepository<User, Long>{

}
