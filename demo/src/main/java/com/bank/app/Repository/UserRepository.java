package com.bank.app.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bank.app.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long>  {

}
