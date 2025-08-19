package com.banking.auth;

import com.banking.auth.entity.Role;
import com.banking.auth.entity.User;
import com.banking.auth.entity.UserRole;
import com.banking.auth.repository.RoleRepository;
import com.banking.auth.repository.UserRepository;
import com.banking.auth.repository.UserRoleRepository;
import jakarta.transaction.Transactional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository; // JPA repository
    private final UserRoleRepository userRoleRepository;
    private final RoleRepository roleRepository;

    public CustomUserDetailsService(UserRepository userRepository, UserRoleRepository userRoleRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findUsersByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        List<UserRole> roleIds = userRoleRepository.findUserRolesByUserId(user.getId())
                .orElseThrow(() -> new UsernameNotFoundException("UserRole not found"));
        String[] roleIdArray = roleIds.stream()
                .map((userRole -> userRole.getRole().getId().toString()))
                .toArray(String[]::new);

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPasswordHash()) // đã hash bằng BCrypt
                .roles(roleIdArray)
                .build();
    }

    @Transactional
    public void saveNewUser(String username, String rawPassword, String roleName, PasswordEncoder passwordEncoder) {
        try {
            User user = new User();
            user.setEmail(username);
            user.setPasswordHash(passwordEncoder.encode(rawPassword));
            userRepository.save(user);

            // Find role, or create new if not exists
            Role role = roleRepository.findByName(roleName)
                    .orElseGet(() -> {
                        Role newRole = new Role();
                        newRole.setName(roleName);
                        return roleRepository.save(newRole);
                    });


            UserRole userRole = new UserRole();
            userRole.setUser(user);
            userRole.setRole(role);
            userRoleRepository.save(userRole);
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Email already exists", e);
        }
    }
}

