package kh.edu.istad.restapi.repository;

import kh.edu.istad.restapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository  extends JpaRepository<User, UUID> {

    // Native SQL Query
    @Query(
            value = """
                SELECT EXISTS(
                    SELECT u.id, u.username
                    FROM User AS u
                    WHERE u.username = ?1
                )
                """,
            nativeQuery = false
    )
    boolean checkUsername(String username);

    boolean existsByUsername(String username);

    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameAndIsActive(String username, Boolean isActive);

    List<User> findAllByIsActive(Boolean isActive);
}
