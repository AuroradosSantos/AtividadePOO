package com.example.demo.repository;

import com.example.demo.model.Livro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest(properties = {"spring.jpa.database-platform=org.hibernate.dialect.H2Dialect", "spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect"})
class LivroRepositoryTest {
    @Autowired
    private LivroRepository repository;

    @Test
    void salvaEBuscaLivro() {
        Livro salvo = repository.save(novoLivro("Livro teste"));
        assertNotNull(salvo.getId());
        assertTrue(repository.findById(salvo.getId()).isPresent());
    }

    @Test
    void listaLivros() {
        repository.save(novoLivro("Livro teste"));
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void excluiLivro() {
        Livro salvo = repository.save(novoLivro("Livro teste"));
        repository.deleteById(salvo.getId());
        assertFalse(repository.existsById(salvo.getId()));
    }

    private Livro novoLivro(String titulo) {
        Livro livro = new Livro();
        livro.setTitulo(titulo);
        livro.setAutor("Autor teste");
        livro.setCodigoIsbn("isbn-teste");
        livro.setPreco(new BigDecimal("12.50"));
        livro.setAnoPublicacao(LocalDate.of(2025, 1, 1));
        return livro;
    }
}


