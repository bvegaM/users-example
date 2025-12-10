package com.vega.user.service.impl;

import com.vega.user.domain.User;
import com.vega.user.entity.UserEntity;
import com.vega.user.mapper.UserEntityMapper;
import com.vega.user.repository.UserEntityRepository;
import com.vega.user.service.UserService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

  private final UserEntityRepository userEntityRepository;

  @Override
  public List<User> findAll() {
    return UserEntityMapper.INSTANCE.toDomains(
        userEntityRepository.findAll()
    );
  }

  @Override
  public User save(User user) {
    UserEntity userEntity = UserEntityMapper.INSTANCE.toEntity(user);
    return UserEntityMapper.INSTANCE.toDomain(
        userEntityRepository.save(userEntity)
    );
  }
}
