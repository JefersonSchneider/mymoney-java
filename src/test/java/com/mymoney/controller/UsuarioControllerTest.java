package com.mymoney.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.mymoney.model.Usuario;

public class UsuarioControllerTest {

	@Test
	void testCriarUsuario() {
		Usuario usuario = new Usuario("Jeferson", "jeferson@email.com", "123456");
		usuario.setId(1L);

		assertEquals(1L, usuario.getId());
		assertEquals("Jeferson", usuario.getNome());
		assertEquals("jeferson@email.com", usuario.getEmail());
		assertEquals("123456", usuario.getSenha());
	}

	@Test
	void testAlterarDadosUsuario() {
		Usuario usuario = new Usuario("Maria", "maria@email.com", "123");
		usuario.setId(2L);

		usuario.setNome("Maria Silva");
		usuario.setEmail("maria.silva@email.com");
		usuario.setSenha("novaSenha");

		assertEquals("Maria Silva", usuario.getNome());
		assertEquals("maria.silva@email.com", usuario.getEmail());
		assertEquals("novaSenha", usuario.getSenha());
	}
}