package com.bbb.medical.auth.service;

import com.bbb.medical.auth.entity.User;
import com.bbb.medical.common.PageResult;

public interface UserService {

    User create(User user);

    User getById(Long id);

    PageResult<User> page(long page, long size, String keyword);

    User update(Long id, User user);

    void delete(Long id);
}
