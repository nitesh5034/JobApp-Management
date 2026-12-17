package com.spb.repository;

import com.spb.entity.PortalUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PortalUserRepository
        extends JpaRepository<PortalUser, Long> {

    Optional<PortalUser> findByUsername(String username);

    boolean existsByUsernameIgnoreCase(String username);

    boolean existsByEmailIgnoreCase(String email);
}