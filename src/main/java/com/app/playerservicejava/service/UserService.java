package com.app.playerservicejava.service;

import com.app.playerservicejava.model.RegisterRequest;
import com.app.playerservicejava.model.Role;
import com.app.playerservicejava.model.RoleName;
import com.app.playerservicejava.model.User;
import com.app.playerservicejava.repository.RoleRepository;
import com.app.playerservicejava.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
  private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private RoleRepository roleRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  public User register(RegisterRequest request) {

    // 1️⃣ check if user exists
    if (userRepository.findByUsername(request.getUsername()).isPresent()) {
      throw new RuntimeException("Username already taken");
    }

    // 2️⃣ fetch default role
    Role userRole = roleRepository.findByName(RoleName.ROLE_SCOUT)
        .orElseThrow(() -> new RuntimeException("Default role not found"));

    // 3️⃣ create user
    User user = new User();
    user.setUsername(request.getUsername());
    user.setPassword(passwordEncoder.encode(request.getPassword()));

    // 4️⃣ assign role
    user.getRoles().add(userRole);

    // 5️⃣ save
    return userRepository.save(user);
  }
}
