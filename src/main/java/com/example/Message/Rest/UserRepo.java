package com.example.Message.Rest;

import com.example.Message.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<User, String> {
    @Query("Select u.email from User u")
    List<String> findAllEmails();

}
