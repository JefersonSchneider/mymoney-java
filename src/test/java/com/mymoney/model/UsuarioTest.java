package com.mymoney.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class UsuarioTest {

	@Test
	void testConstrutorComParametros() {
		Usuario usuario = new Usuario("Jeferson", "jeferson@email.com", "123456");
		usuario.setId(1L);

		assertEquals(1L, usuario.getId());
		assertEquals("Jeferson", usuario.getNome());
		assertEquals("jeferson@email.com", usuario.getEmail());
		assertEquals("123456", usuario.getSenha());
	}

	@Test
	void testConstrutorVazioESetters() {
		Usuario usuario = new Usuario();
		usuario.setId(2L);
		usuario.setNome("Maria");
		usuario.setEmail("maria@email.com");
		usuario.setSenha("abc123");

		assertEquals(2L, usuario.getId());
		assertEquals("Maria", usuario.getNome());
		assertEquals("maria@email.com", usuario.getEmail());
		assertEquals("abc123", usuario.getSenha());
	}
}