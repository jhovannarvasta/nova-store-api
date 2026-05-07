package com.nova.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nova.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    @Query("""
            select distinct u
            from User u
            join fetch u.userRoles ur
            join fetch ur.role r
            where u.email = :email
            """)
    Optional<User> findOneByEmail(@Param("email") String email);
}
