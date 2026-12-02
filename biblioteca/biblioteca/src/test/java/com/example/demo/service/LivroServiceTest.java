package com.example.demo.service;

import com.example.demo.model.Livro;
import com.example.demo.repository.LivroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LivroServiceTest {
    private LivroRepository repository;
    private LivroService service;
    private Livro livro;

    @BeforeEach
    void setUp() {
        repository = mock(LivroRepository.class);
        service = new LivroService(repository);
        livro = new Livro();
        livro.setTitulo("Livro1");
        livro.setAutor("Autor1");
        livro.setCodigoIsbn("isbn1");
        livro.setPreco(new BigDecimal("10.00"));
        livro.setAnoPublicacao(LocalDate.of(2025, 1, 1));
    }

    @Test
    void criarSalvaLivro() {
        when(repository.save(livro)).thenReturn(livro);
        assertSame(livro, service.criar(livro));
        verify(repository).save(livro);
    }

    @Test
    void listarRetornaTodos() {
        when(repository.findAll()).thenReturn(List.of(livro));
        assertEquals(List.of(livro), service.listar());
    }

    @Test
    void buscarPorIdDelegaAoRepository() {
        when(repository.findById(1L)).thenReturn(Optional.of(livro));
        assertEquals(Optional.of(livro), service.buscarPorId(1L));
    }

    @Test
    void atualizarAlteraESalvaLivroExistente() {
        Livro dados = new Livro();
        dados.setTitulo("Livro atualizado");
        dados.setAutor("Autor atualizado");
        dados.setCodigoIsbn("isbn-atualizado");
        dados.setPreco(new BigDecimal("25.50"));
        dados.setAnoPublicacao(LocalDate.of(2026, 2, 1));
        when(repository.findById(1L)).thenReturn(Optional.of(livro));
        when(repository.save(livro)).thenReturn(livro);

        Optional<Livro> resultado = service.atualizar(1L, dados);

        assertTrue(resultado.isPresent());
        assertEquals("Livro atualizado", livro.getTitulo());
        assertEquals("Autor atualizado", livro.getAutor());
        assertEquals("isbn-atualizado", livro.getCodigoIsbn());
        assertEquals(new BigDecimal("25.50"), livro.getPreco());
        assertEquals(LocalDate.of(2026, 2, 1), livro.getAnoPublicacao());
        verify(repository).save(livro);
    }

    @Test
    void atualizarRetornaVazioQuandoNaoExiste() {
        when(repository.findById(1L)).thenReturn(Optional.empty());
        assertTrue(service.atualizar(1L, livro).isEmpty());
        verify(repository, never()).save(any());
    }

    @Test
    void excluirRetornaTrueEApagaQuandoExiste() {
        when(repository.existsById(1L)).thenReturn(true);
        assertTrue(service.excluir(1L));
        verify(repository).deleteById(1L);
    }

    @Test
    void excluirRetornaFalseQuandoNaoExiste() {
        when(repository.existsById(1L)).thenReturn(false);
        assertFalse(service.excluir(1L));
        verify(repository, never()).deleteById(any());
    }
}
