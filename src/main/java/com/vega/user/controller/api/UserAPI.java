package com.vega.user.controller.api;

import com.vega.user.dto.UserDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

public interface UserAPI {
@RequestMapping("/v1/users")

  @PostMapping
  ResponseEntity<UserDto> save(@RequestBody UserDto userDto);

}
