package com.app.playerservicejava.repository;
import com.app.playerservicejava.model.Player;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, String> {
  // Filter by one field
    List<Player> findAllByBirthYear(String birthYear);
}
