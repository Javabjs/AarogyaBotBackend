package com.AarogyaBot.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.AarogyaBot.model.Role;

public interface RoleRepository extends JpaRepository<Role, UUID>  {

}
