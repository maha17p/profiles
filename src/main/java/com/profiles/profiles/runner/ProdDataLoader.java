package com.profiles.profiles.runner;

import com.profiles.profiles.modal.User;
import com.profiles.profiles.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class ProdDataLoader implements CommandLineRunner {

    private final UserRepository userRepository;

    public ProdDataLoader(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args){
        if(userRepository.count() == 0){
            userRepository.save(new User("admin", "admin@gmail.com"));
        }
        System.out.println("prod data is loaded");
    }
}
