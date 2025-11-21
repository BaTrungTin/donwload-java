package com.evcoownership.coowner;

import com.evcoownership.coowner.model.Role;
import com.evcoownership.coowner.model.User;
import com.evcoownership.coowner.repository.RoleRepository;
import com.evcoownership.coowner.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@SpringBootApplication
public class CoOwnerApplication {

    public static void main(String[] args) {
        SpringApplication.run(CoOwnerApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(UserRepository userRepo,
                               RoleRepository roleRepo,
                               PasswordEncoder passwordEncoder) {
        return args -> {

            Role adminRole = roleRepo.findByName("ADMIN").orElse(null);
            if (adminRole == null) {
                adminRole = new Role();
                adminRole.setName("ADMIN");
                roleRepo.save(adminRole);
            }

            if (!userRepo.findByEmail("admin@example.com").isPresent()) {
                User admin = new User();
                admin.setEmail("admin@example.com");
                admin.setFullName("Administrator");
                admin.setPassword(passwordEncoder.encode("123456"));
                admin.setRoles(Set.of(adminRole));

                userRepo.save(admin);
                System.out.println(">>> Created default ADMIN account");
            } else {
                System.out.println(">>> ADMIN account already exists");
            }
        };
    }
}
