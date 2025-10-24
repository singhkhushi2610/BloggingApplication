package com.blog.repositories;

import com.blog.entities.Role;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RoleRepository extends MongoRepository<Role, String> {
    
    Optional<Role> findByName(String name);
    
    boolean existsByName(String name);
}
