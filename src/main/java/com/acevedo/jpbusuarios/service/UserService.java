package com.acevedo.jpbusuarios.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.acevedo.jpbusuarios.model.User;
import com.acevedo.jpbusuarios.repository.UserRepository;

@Service
public class UserService {

	private final UserRepository repo = new UserRepository();

	public UserService() {
	}

	public List<User> obtenerTodos() {
		return repo.findAll();
	}

	public void registrar(User user) {
		repo.save(user);
	}

	public boolean eliminar(Long id) {
		return repo.delete(id);
	}

}
