package com.banking.auth.repository;

import com.banking.auth.entity.UserRole;
import com.banking.auth.entity.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, UserRoleId> {

    Optional<List<UserRole>> findUserRolesByUserId(Long id);
}
