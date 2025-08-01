package com.testando.aulajpa.application;


import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.testando.aulajpa.dominio.Pessoa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;


@SpringBootApplication
public class AulajpaApplication {

	public static void main(String[] args) {
		

		EntityManagerFactory emf = jakarta.persistence.Persistence.createEntityManagerFactory("exemplo-jpa");
		EntityManager em = emf.createEntityManager();

		System.err.println();
		System.err.println();
		System.err.println();
		System.err.println(em.find(Pessoa.class, 2));	// find a Pessoa with id 2 


		// close the EntityManagerFactory when done
		em.close();
		emf.close();

	}

}
