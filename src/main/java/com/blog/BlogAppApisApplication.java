package com.blog;

import java.util.*;

import com.blog.config.AppConstants;
import com.blog.entities.Role;
import com.blog.entities.User;
import com.blog.repositories.RoleRepository;
import com.blog.repositories.UserRepository;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class BlogAppApisApplication implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    
    @Value("${app.admin.email:}")
    private String defaultAdminEmail;

    @Value("${app.admin.password:}")
    private String defaultAdminPassword;

    public BlogAppApisApplication(RoleRepository roleRepository, UserRepository userRepository) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(BlogAppApisApplication.class, args);
    }

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    @Override
    public void run(String... args) {
        insertRoleIfNotExists(AppConstants.ADMIN, "ROLE_ADMIN");
        insertRoleIfNotExists(AppConstants.USER, "ROLE_USER");
        createDefaultAdminIfNotExists();
    }

    private void insertRoleIfNotExists(String id, String name) {
        Optional<Role> role = roleRepository.findById(id);
        if (role.isEmpty()) {
            Role newRole = new Role();
            newRole.setId(id);
            newRole.setName(name);
            roleRepository.save(newRole);
            System.out.println("Inserted: " + name);
        }
    }

    private void createDefaultAdminIfNotExists() {
        if (defaultAdminEmail == null || defaultAdminEmail.isBlank() ||
            defaultAdminPassword == null || defaultAdminPassword.isBlank()) {
            System.out.println("Skipping default admin creation. No ADMIN_EMAIL/ADMIN_PASSWORD provided.");
            return;
        }

        Optional<User> existingAdmin = userRepository.findByEmail(defaultAdminEmail);
        if (existingAdmin.isEmpty()) {
            User admin = new User();
            admin.setName("Super Admin");
            admin.setEmail(defaultAdminEmail);
            admin.setPassword(passwordEncoder.encode(defaultAdminPassword));

            Role adminRole = roleRepository.findById(AppConstants.ADMIN)
                    .orElseThrow(() -> new RuntimeException("Admin role not found"));

            Set<Role> roles = new HashSet<>();
            roles.add(adminRole);
            admin.setRoles(roles);

            userRepository.save(admin);
            System.out.println("Default admin created with email: " + defaultAdminEmail);
        }
    }
}
