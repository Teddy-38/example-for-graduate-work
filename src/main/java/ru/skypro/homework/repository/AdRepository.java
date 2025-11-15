package example.src.main.java.ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import your.package.name.model.AdEntity;

public interface AdRepository extends JpaRepository<AdEntity, Integer> {
}