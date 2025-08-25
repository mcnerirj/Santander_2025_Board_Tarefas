package com.br.service;

import com.br.domain.model.User;

public interface UserService {
    User findByid(long id);

    User create (User userToCreate);
}
