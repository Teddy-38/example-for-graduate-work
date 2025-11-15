package example.src.main.java.ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import your.package.name.model.CommentEntity;
import java.util.List;

public interface CommentRepository extends JpaRepository<CommentEntity, Integer> {
    List<CommentEntity> findAllByAdId(Integer adId);
}