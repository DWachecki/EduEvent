package pl.io.backend.users.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.io.backend.users.entities.UserEnt;
import pl.io.backend.users.models.User;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<UserEnt, UUID> {
    Optional<UserEnt> findByUsername(String username);
}
