package com.mymoney.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.mymoney.model.Usuario;
import com.mymoney.repository.UsuarioRepository;

public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    public UsuarioServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSalvarUsuario() {
        Usuario usuario = new Usuario("Jeferson", "jeferson@email.com", "123456");
        usuario.setId(1L);

        when(usuarioRepository.save(usuario)).thenReturn(usuario);

        Usuario salvo = usuarioService.salvar(usuario);

        assertNotNull(salvo);
        assertEquals(1L, salvo.getId());
        assertEquals("Jeferson", salvo.getNome());
    }

    @Test
    void testListarUsuarios() {
        Usuario u1 = new Usuario("Maria", "maria@email.com", "123");
        u1.setId(1L);
        Usuario u2 = new Usuario("João", "joao@email.com", "456");
        u2.setId(2L);

        when(usuarioRepository.findAll()).thenReturn(Arrays.asList(u1, u2));

        List<Usuario> usuarios = usuarioService.listarTodos();

        assertEquals(2, usuarios.size());
        assertEquals("Maria", usuarios.get(0).getNome());
        assertEquals("João", usuarios.get(1).getNome());
    }

    @Test
    void testBuscarPorId() {
        Usuario usuario = new Usuario("Carlos", "carlos@email.com", "789");
        usuario.setId(3L);

        when(usuarioRepository.findById(3L)).thenReturn(Optional.of(usuario));

        Usuario encontrado = usuarioService.buscarPorId(3L);

        assertNotNull(encontrado);
        assertEquals("Carlos", encontrado.getNome());
    }

    @Test
    void testDeletarUsuario() {
        doNothing().when(usuarioRepository).deleteById(1L);

        usuarioService.deletar(1L);

        verify(usuarioRepository, times(1)).deleteById(1L);
    }
}