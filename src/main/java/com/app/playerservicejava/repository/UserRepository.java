package com.app.playerservicejava.repository;
import com.app.playerservicejava.model.Player;
import com.app.playerservicejava.model.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
    Optional<User> findByUsername(String name);
}
