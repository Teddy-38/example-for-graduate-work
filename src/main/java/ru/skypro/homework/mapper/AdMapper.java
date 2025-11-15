package example.src.main.java.ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import your.package.name.dto.Ad;
import your.package.name.dto.CreateOrUpdateAd;
import yourpackage.name.dto.ExtendedAd;
import your.package.name.model.AdEntity;

@Mapper(componentModel = "spring")
public interface AdMapper {

    @Mapping(source = "id", target = "pk")
    @Mapping(source = "author.id", target = "author")
    @Mapping(target = "image", expression = "java(\"/ads/image/\" + entity.getId())")
    Ad toAdDto(AdEntity entity);

    @Mapping(source = "pk", target = "id")
    @Mapping(source = "author", target = "author.id")
    AdEntity toAdEntity(Ad dto);

    @Mapping(source = "id", target = "pk")
    @Mapping(source = "author.firstName", target = "authorFirstName")
    @Mapping(source = "author.lastName", target = "authorLastName")
    @Mapping(source = "author.email", target = "email")
    @Mapping(source = "author.phone", target = "phone")
    @Mapping(target = "image", expression = "java(\"/ads/image/\" + entity.getId())")
    ExtendedAd toExtendedAdDto(AdEntity entity);

    AdEntity createOrUpdateAdToAdEntity(CreateOrUpdateAd dto);
}