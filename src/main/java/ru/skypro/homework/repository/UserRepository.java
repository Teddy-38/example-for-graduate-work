package example.src.main.java.ru.skypro.homework.repository;

import example.src.main.java.ru.skypro.homework.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    Optional<UserEntity> findByEmail(String email);
}