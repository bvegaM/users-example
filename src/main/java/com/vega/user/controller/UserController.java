package com.vega.user.controller;

import com.vega.user.controller.api.UserAPI;
import com.vega.user.domain.User;
import com.vega.user.dto.UserDto;
import com.vega.user.mapper.UserDtoMapper;
import com.vega.user.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class UserController implements UserAPI {
  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @Override
  public ResponseEntity<UserDto> save(UserDto userDto) {
    User user  = userService.save(UserDtoMapper.INSTANCE.toDomain(userDto));
    return new ResponseEntity<>(UserDtoMapper.INSTANCE.toDto(user),
        HttpStatus.CREATED);
  }
}
