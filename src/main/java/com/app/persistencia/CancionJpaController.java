package com.app.persistencia;

import com.app.logica.Cancion;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

public class CancionJpaController {

	// "Fábrica" de conexiones con la base de datos.
	private EntityManagerFactory emf = null;

	// El nombre tiene que coincidir con el de la unidad en persistence.xml.
	public CancionJpaController() {
		emf = Persistence.createEntityManagerFactory("mi-unidad-jpa");
	}

	// Devuelve un nuevo EntityManager (una conexión lista para trabajar).
	public EntityManager getEntityManager() {
		return emf.createEntityManager();
	}

	// CREAR: guarda una Canción en la base de datos.
	public void crear(Cancion canc) {
		EntityManager em = null;
		try {
			em = getEntityManager();
			em.getTransaction().begin();
			em.persist(canc);
			em.getTransaction().commit();
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}

	// BUSCAR UNO: busca una Cancion por su id. Si no existe, devuelve null.
	public Cancion buscarUno(int id) {
		EntityManager em = getEntityManager();
		try {
			return em.find(Cancion.class, id);
		} finally {
			em.close();
		}
	}

	// BUSCAR TODOS: devuelve una lista con todas las canciones.
	public List<Cancion> buscarTodos() {
		EntityManager em = getEntityManager();
		try {
			return em.createQuery("SELECT c FROM Cancion c", Cancion.class).getResultList();
		} finally {
			em.close();
		}
	}

	// EDITAR: actualiza una canción que ya existe (merge, porque ya tiene id).
	public void editar(Cancion canc) {
		EntityManager em = null;
		try {
			em = getEntityManager();
			em.getTransaction().begin();
			em.merge(canc);
			em.getTransaction().commit();
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}

	// ELIMINAR: find para obtener la entidad administrada y después remove.
	public void eliminar(int id) {
		EntityManager em = null;
		try {
			em = getEntityManager();
			em.getTransaction().begin();
			Cancion canc = em.find(Cancion.class, id);
			if (canc != null) {
				em.remove(canc);
			}
			em.getTransaction().commit();
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}

}
