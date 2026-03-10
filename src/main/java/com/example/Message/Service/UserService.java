package com.example.Message.Service;

import com.example.Message.Dto.UserDto;
import com.example.Message.Entity.User;
import com.example.Message.Rest.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class UserService {
    @Autowired
    private UserRepo userRepo;
    public void createAccount(UserDto userDto) {
        User user=new User();
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        userRepo.save(user);
    }

    public List<String> getAllUsers() {
        return userRepo.findAllEmails();
    }
    public boolean login(UserDto userDto){

        Optional<User> user = userRepo.findById(userDto.getEmail());

        if(user.isPresent()){
            return user.get().getPassword().equals(userDto.getPassword());
        }

        return false;
    }

}
