package com.vega.user.mapper;

import com.vega.user.domain.User;
import com.vega.user.entity.UserEntity;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserEntityMapper {
  UserEntityMapper INSTANCE = Mappers.getMapper(UserEntityMapper.class);

  UserEntity toEntity(User user);
  List<UserEntity> toEntities(List<User> users);

  User toDomain(UserEntity userEntity);
  List<User> toDomains(List<UserEntity> userEntities);

}
