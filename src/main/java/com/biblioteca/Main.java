package com.biblioteca;

import com.biblioteca.model.*;
import jakarta.persistence.*;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("biblioteca-jpa");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        // Criando Autor
        Autor autor = new Autor("Machado de Assis", "Brasileira");
        em.persist(autor);

        // Criando Editora
        Editora editora = new Editora("Companhia das Letras", "São Paulo");
        em.persist(editora);

        // Criando Livro
        Livro livro = new Livro(
            "Dom Casmurro",
            1899,
            "978-8535902778",
            new BigDecimal("39.90"),
            TipoPublicacao.IMPRESSO,
            autor,
            editora
        );
        em.persist(livro);

        em.getTransaction().commit();

        System.out.println("Livro salvo com sucesso! ID: " + livro.getId());

        em.close();
        emf.close();
    }
}
