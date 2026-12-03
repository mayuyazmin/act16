package com.app.persistencia;

import com.app.logica.Artista;
import com.app.logica.Cancion;
import java.util.List;

public class ControladoraPersistencia {

	ArtistaJpaController artistaJpa = new ArtistaJpaController();
	CancionJpaController cancionJpa = new CancionJpaController();

	// ---------------- ARTISTA ----------------

	public void crearArtista(Artista artista) {
		artistaJpa.crear(artista);
	}

	public Artista buscarArtista(int id) {
		return artistaJpa.buscarUno(id);
	}

	public List<Artista> buscarTodosLosArtistas() {
		return artistaJpa.buscarTodos();
	}

	public void editarArtista(Artista artista) {
		artistaJpa.editar(artista);
	}

	public void eliminarArtista(int id) {
		artistaJpa.eliminar(id);
	}

	// ---------------- CANCION ----------------

	public void crearCancion(Cancion cancion) {
		cancionJpa.crear(cancion);
	}

	public Cancion buscarCancion(int id) {
		return cancionJpa.buscarUno(id);
	}

	public List<Cancion> buscarTodasLasCanciones() {
		return cancionJpa.buscarTodos();
	}

	public void editarCancion(Cancion cancion) {
		cancionJpa.editar(cancion);
	}

	public void eliminarCancion(int id) {
		cancionJpa.eliminar(id);
	}

}
