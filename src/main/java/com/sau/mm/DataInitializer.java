package com.sau.mm;

import com.sau.mm.model.Role;
import com.sau.mm.model.User;
import com.sau.mm.repository.RoleRepository;
import com.sau.mm.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository,
                           UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_ADMIN")));

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_USER")));

        if (userRepository.findByUsername("admin").isEmpty()) {
            Set<Role> roles = new HashSet<>();
            roles.add(adminRole);
            roles.add(userRole);

            User admin = new User(null, "admin", passwordEncoder.encode("1234"), roles);
            userRepository.save(admin);
        }

        if (userRepository.findByUsername("user").isEmpty()) {
            Set<Role> roles = new HashSet<>();
            roles.add(userRole);

            User user = new User(null, "user", passwordEncoder.encode("1234"), roles);
            userRepository.save(user);
        }
    }
}
