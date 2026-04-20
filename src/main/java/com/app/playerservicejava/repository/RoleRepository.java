package com.app.playerservicejava.repository;
import com.app.playerservicejava.model.Player;
import com.app.playerservicejava.model.Role;
import com.app.playerservicejava.model.RoleName;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, String> {

    Optional<Role> findByName(RoleName name);
}
