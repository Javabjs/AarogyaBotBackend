package com.AarogyaBot.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.AarogyaBot.model.JwtRequest;
import com.AarogyaBot.model.JwtResponse;
import com.AarogyaBot.model.Role;
import com.AarogyaBot.model.User;


public interface UserService {
	User createUser(User user);
	Optional<User> getUserByUuid(UUID uuid );
	List<User> getAllUser();
	String deleteByUuid(UUID uuid);
	User updateByUuid(UUID uuid, User user);
	String registerUser(User user);
	JwtResponse loginUser(JwtRequest jwtRequest);
	

}
