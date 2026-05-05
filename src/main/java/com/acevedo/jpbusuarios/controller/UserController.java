package com.acevedo.jpbusuarios.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.acevedo.jpbusuarios.model.User;
import com.acevedo.jpbusuarios.service.UserService;

@RestController
@RequestMapping("/usuarios")
public class UserController {

	private final UserService service;

	public UserController(UserService service) {
		this.service = service;
	}

	// GET /usuarios
	@GetMapping
	public List<User> getUsuarios() {
		return service.obtenerTodos();
	}

	// POST /usuarios  Body: {"id":4,"nombre":"Pedro","correo":"pedro@correo.com","edad":28}
	@PostMapping
	public String postUsuario(@RequestBody User user) {
		service.registrar(user);
		return "Usuario registrado correctamente.";
	}

	// DELETE /usuarios/1
	@DeleteMapping("/{id}")
	public String deleteUsuario(@PathVariable Long id) {
		return service.eliminar(id) ? "Usuario eliminado correctamente." : "Usuario no encontrado.";
	}

}
