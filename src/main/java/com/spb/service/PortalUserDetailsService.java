package com.spb.service;

import com.spb.repository.PortalUserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class PortalUserDetailsService implements  UserDetailsService {

    private final PortalUserRepository repository;

    public PortalUserDetailsService(
            PortalUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));
    }
}