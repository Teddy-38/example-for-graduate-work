package example.src.main.java.ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import your.package.name.model.UserEntity;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    Optional<UserEntity> findByEmail(String email);
}