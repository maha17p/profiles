package com.profiles.profiles.runner;


import com.profiles.profiles.modal.User;
import com.profiles.profiles.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class DevDataLoader implements CommandLineRunner {
    private final UserRepository userRepository;

    public DevDataLoader(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args){
        userRepository.save(new User("DEV User","devuser@gmail.com"));
        System.out.println("Dev Data is updated");
    }
}
