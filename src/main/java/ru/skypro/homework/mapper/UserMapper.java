package example.src.main.java.ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import your.package.name.dto.Register;
import your.package.name.dto.User;
import your.package.name.model.UserEntity;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "image", expression = "java(\"/users/image/\" + entity.getId())")
    User toUserDto(UserEntity entity);

    UserEntity toUserEntity(User dto);

    UserEntity registerDtoToUserEntity(Register dto);
}