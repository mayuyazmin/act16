package com.app.persistencia;

import com.app.logica.Artista;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

public class ArtistaJpaController {

	// "Fábrica" de conexiones (EntityManagerFactory).
	// Sirve para crear EntityManager, que son los que realmente hablan con la BD.
	private EntityManagerFactory emf = null;

	// El nombre tiene que coincidir con el de la unidad en persistence.xml.
	public ArtistaJpaController() {
		emf = Persistence.createEntityManagerFactory("mi-unidad-jpa");
	}

	// Devuelve un nuevo EntityManager ("dame un empleado que se conecte a la base").
	public EntityManager getEntityManager() {
		return emf.createEntityManager();
	}

	// CREAR: guarda un Artista en la base de datos.
	public void crear(Artista art) {
		EntityManager em = null;
		try {
			em = getEntityManager();
			em.getTransaction().begin();
			em.persist(art);
			em.getTransaction().commit();
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}

	// BUSCAR UNO: busca un artista por su id. Si no existe, devuelve null.
	public Artista buscarUno(int id) {
		EntityManager em = getEntityManager();
		try {
			return em.find(Artista.class, id);
		} finally {
			em.close();
		}
	}

	// BUSCAR TODOS: devuelve una lista con todos los artistas.
	public List<Artista> buscarTodos() {
		EntityManager em = getEntityManager();
		try {
			return em.createQuery("SELECT a FROM Artista a", Artista.class).getResultList();
		} finally {
			em.close();
		}
	}

	// EDITAR: actualiza un artista que ya existe.
	// Usamos merge (y no persist) porque el objeto ya tiene id: merge actualiza la fila existente.
	public void editar(Artista art) {
		EntityManager em = null;
		try {
			em = getEntityManager();
			em.getTransaction().begin();
			em.merge(art);
			em.getTransaction().commit();
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}

	// ELIMINAR: borra el artista con ese id.
	// Primero hacemos find para obtener el objeto administrado por este EntityManager,
	// porque remove necesita una entidad y no solo un id.
	public void eliminar(int id) {
		EntityManager em = null;
		try {
			em = getEntityManager();
			em.getTransaction().begin();
			Artista art = em.find(Artista.class, id);
			if (art != null) {
				em.remove(art);
			}
			em.getTransaction().commit();
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}

}
