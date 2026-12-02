package com.example.demo.controller;

import com.example.demo.model.Livro;
import com.example.demo.service.LivroService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LivroControllerTest {
    private LivroService service;
    private LivroController controller;
    private Livro livro;

    @BeforeEach
    void setUp() {
        service = mock(LivroService.class);
        controller = new LivroController(service);
        livro = new Livro();
        livro.setTitulo("Livro1");
        livro.setAutor("Autor1");
        livro.setCodigoIsbn("isbn1");
        livro.setPreco(new BigDecimal("10.00"));
        livro.setAnoPublicacao(LocalDate.of(2025, 1, 1));
    }

    @Test
    void criarRetorna201ELivroSalvo() {
        when(service.criar(livro)).thenReturn(livro);
        var resposta = controller.criar(livro);
        assertEquals(HttpStatus.CREATED, resposta.getStatusCode());
        assertSame(livro, resposta.getBody());
    }

    @Test
    void listarRetornaLivros() {
        when(service.listar()).thenReturn(List.of(livro));
        assertEquals(List.of(livro), controller.listar());
    }

    @Test
    void buscarPorIdRetorna200QuandoEncontrado() {
        when(service.buscarPorId(1L)).thenReturn(Optional.of(livro));
        var resposta = controller.buscarPorId(1L);
        assertEquals(HttpStatus.OK, resposta.getStatusCode());
        assertSame(livro, resposta.getBody());
    }

    @Test
    void buscarPorIdRetorna404QuandoAusente() {
        when(service.buscarPorId(1L)).thenReturn(Optional.empty());
        assertEquals(HttpStatus.NOT_FOUND, controller.buscarPorId(1L).getStatusCode());
    }

    @Test
    void atualizarRetorna200QuandoEncontrado() {
        when(service.atualizar(1L, livro)).thenReturn(Optional.of(livro));
        var resposta = controller.atualizar(1L, livro);
        assertEquals(HttpStatus.OK, resposta.getStatusCode());
        assertSame(livro, resposta.getBody());
    }

    @Test
    void atualizarRetorna404QuandoAusente() {
        when(service.atualizar(1L, livro)).thenReturn(Optional.empty());
        assertEquals(HttpStatus.NOT_FOUND, controller.atualizar(1L, livro).getStatusCode());
    }

    @Test
    void excluirRetorna204QuandoExcluido() {
        when(service.excluir(1L)).thenReturn(true);
        assertEquals(HttpStatus.NO_CONTENT, controller.excluir(1L).getStatusCode());
    }

    @Test
    void excluirRetorna404QuandoAusente() {
        when(service.excluir(1L)).thenReturn(false);
        assertEquals(HttpStatus.NOT_FOUND, controller.excluir(1L).getStatusCode());
    }
}
