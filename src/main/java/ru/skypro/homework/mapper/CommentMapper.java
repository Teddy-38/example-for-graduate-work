package example.src.main.java.ru.skypro.homework.mapper;

import example.src.main.java.ru.skypro.homework.dto.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import your.package.name.model.CommentEntity;

@Mapper(componentModel = "spring")
public interface CommentMapper {

    @Mapping(source = "id", target = "pk")
    @Mapping(source = "author.id", target = "author")
    @Mapping(source = "author.firstName", target = "authorFirstName")
    @Mapping(target = "authorImage", expression = "java(\"/users/image/\" + entity.getAuthor().getId())")
    Comment toCommentDto(CommentEntity entity);

    @Mapping(source = "pk", target = "id")
    CommentEntity toCommentEntity(Comment dto);
}
