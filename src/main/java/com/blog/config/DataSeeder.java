package com.blog.config;

import java.util.*;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.blog.config.AppConstants;
import com.blog.entities.Role;
import com.blog.entities.User;
import com.blog.repositories.RoleRepository;
import com.blog.repositories.UserRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email:}")
    private String defaultAdminEmail;

    @Value("${app.admin.password:}")
    private String defaultAdminPassword;

    public DataSeeder(RoleRepository roleRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        insertRoleIfNotExists(AppConstants.ADMIN, "ROLE_ADMIN");
        insertRoleIfNotExists(AppConstants.USER, "ROLE_USER");
        createDefaultAdminIfNotExists();
    }

    private void insertRoleIfNotExists(String id, String name) {
        if (roleRepository.findById(id).isEmpty()) {
            Role role = new Role();
            role.setId(id);
            role.setName(name);
            roleRepository.save(role);
            System.out.println(" Inserted role: " + name);
        }
    }

    private void createDefaultAdminIfNotExists() {
        if (defaultAdminEmail == null || defaultAdminEmail.isBlank() ||
                defaultAdminPassword == null || defaultAdminPassword.isBlank()) {
            System.out.println(" Skipping default admin creation — email/password not provided.");
            return;
        }

        if (userRepository.findByEmail(defaultAdminEmail).isEmpty()) {
            User admin = new User();
            admin.setName("Super Admin");
            admin.setEmail(defaultAdminEmail);
            admin.setPassword(passwordEncoder.encode(defaultAdminPassword));

            Role adminRole = roleRepository.findById(AppConstants.ADMIN)
                    .orElseThrow(() -> new RuntimeException("Admin role not found"));

            admin.setRoles(Set.of(adminRole));
            userRepository.save(admin);

            System.out.println(" Default admin created: " + defaultAdminEmail);
        }
    }
}
