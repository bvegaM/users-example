package com.vega.user.service;

import com.vega.user.domain.User;
import java.util.List;

public interface UserService {

  List<User> findAll();

  User save(User user);
}
