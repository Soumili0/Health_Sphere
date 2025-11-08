package com.codeyk.full.stack.service;

import com.codeyk.full.stack.model.User;

public interface UserService {

	public User saveUser(User user);

	public void removeSessionMessage();

}