package com.app.playerservicejava;

import com.app.playerservicejava.model.Role;
import com.app.playerservicejava.model.RoleName;
import com.app.playerservicejava.model.User;
import com.app.playerservicejava.repository.RoleRepository;
import com.app.playerservicejava.repository.UserRepository;
import java.util.Optional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class PlayerServiceJavaApplication {

    public static void main(String[] args) {
        SpringApplication.run(PlayerServiceJavaApplication.class, args);
    }



    @Bean
    CommandLineRunner initData(UserRepository userRepo,
        RoleRepository roleRepo, PasswordEncoder passwordEncoder) {

        return args -> {

            // 1️⃣ Create roles if not exist
//            Role adminRole = roleRepo.findByName(RoleName.ROLE_ADMIN.toString())
//                .orElseGet(() -> roleRepo.save(new Role(null, RoleName.ROLE_ADMIN.)));


            for (RoleName roleName : RoleName.values()) {

                roleRepo.findByName(roleName)
                    .orElseGet(() -> {
                        Role role = new Role();
                        role.setName(roleName);
                        return roleRepo.save(role);
                    });
            }
            System.out.println("Populating Admin");
            Optional<User> existingAdmin = userRepo.findByUsername("admin");
            Optional<Role> adminRole = roleRepo.findByName(RoleName.ROLE_MANAGER);
            if (existingAdmin.isEmpty()) {

                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));

                // 3️⃣ Assign role
                admin.getRoles().add(adminRole.get());

                userRepo.save(admin);

                System.out.println("Admin user created");
            } else {
                System.out.println("Admin already exists");
            }
        };
    }
}
