package com.testando.aulajpa.application;


import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.testando.aulajpa.dominio.Pessoa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;


@SpringBootApplication
public class AulajpaApplication {

	public static void main(String[] args) {
		Pessoa p1 = new Pessoa(null, "Victor Gomes dos Santos", "victor.gomes0777@gmail.com");
		Pessoa p2 = new Pessoa(null, "Mariana Pizzanely", "marianacaradebanana@gmail.com");
		Pessoa p3 = new Pessoa(null, "Rafaela Gonçalves", "rafaelacaradepanela@gmail.coim");

		EntityManagerFactory emf = jakarta.persistence.Persistence.createEntityManagerFactory("exemplo-jpa");
		EntityManager em = emf.createEntityManager();

		// persist salva o objeto no banco de dados
		em.persist(p1);
		em.persist(p2);
		em.persist(p3);

		// commit para confirmar a transação
		em.getTransaction().begin();
		em.getTransaction().commit();	
		System.out.println("Pessoas salvas com sucesso!");
	}

}
