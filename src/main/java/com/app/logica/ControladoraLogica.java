package com.app.logica;

import com.app.persistencia.ControladoraPersistencia;
import java.time.Year;
import java.util.List;

public class ControladoraLogica {

	// La controladora de persistencia se encarga de hablar con la BD.
	ControladoraPersistencia controlPersis = new ControladoraPersistencia();

	// ================= ARTISTA =================

	// Validaciones de un artista. Se usan tanto en el alta como en la edición.
	private void validarArtista(Artista art) throws Exception {
		if (art.getNombre() == null || art.getNombre().isEmpty()) {
			throw new Exception("El artista debe tener un nombre.");
		}
		if (art.getGeneroMusical() == null || art.getGeneroMusical().isEmpty()) {
			throw new Exception("El artista debe tener un género musical.");
		}
		if (art.getEdad() <= 0) {
			throw new Exception("La edad del artista debe ser mayor a 0.");
		}
		if (art.getFechaNacimiento() == null) {
			throw new Exception("El artista debe tener una fecha de nacimiento.");
		}
	}

	public void crearArtista(Artista art) throws Exception {
		validarArtista(art);
		controlPersis.crearArtista(art);
	}

	public List<Artista> listarArtistas() {
		return controlPersis.buscarTodosLosArtistas();
	}

	public Artista buscarUnArtista(int id) {
		return controlPersis.buscarArtista(id);
	}

	// Edita un artista: primero verifica que exista y aplica las mismas validaciones que el alta.
	public void editarArtista(Artista art) throws Exception {
		if (controlPersis.buscarArtista(art.getId()) == null) {
			throw new Exception("No existe un artista con el id " + art.getId() + ".");
		}
		validarArtista(art);
		controlPersis.editarArtista(art);
	}

	// Elimina un artista: primero verifica que exista.
	public void eliminarArtista(int id) throws Exception {
		if (controlPersis.buscarArtista(id) == null) {
			throw new Exception("No existe un artista con el id " + id + ".");
		}
		controlPersis.eliminarArtista(id);
	}

	// ================= CANCIÓN =================

	// Validaciones de una canción. Se usan tanto en el alta como en la edición.
	private void validarCancion(Cancion can) throws Exception {
		if (can.getTitulo() == null || can.getTitulo().isEmpty()) {
			throw new Exception("La canción debe tener un título.");
		}
		if (can.getDuracion() <= 0) {
			throw new Exception("La duración debe ser mayor a 0.");
		}
		if (can.getAnio() < 1900) {
			throw new Exception("El año de la canción debe ser válido.");
		}
		// Validación extra: el año no puede ser futuro.
		if (can.getAnio() > Year.now().getValue()) {
			throw new Exception("El año de la canción no puede ser futuro.");
		}
	}

	public void crearCancion(Cancion can) throws Exception {
		validarCancion(can);
		controlPersis.crearCancion(can);
	}

	public List<Cancion> listarCanciones() {
		return controlPersis.buscarTodasLasCanciones();
	}

	public Cancion buscarUnaCancion(int id) {
		return controlPersis.buscarCancion(id);
	}

	public void editarCancion(Cancion can) throws Exception {
		if (controlPersis.buscarCancion(can.getId()) == null) {
			throw new Exception("No existe una canción con el id " + can.getId() + ".");
		}
		validarCancion(can);
		controlPersis.editarCancion(can);
	}

	public void eliminarCancion(int id) throws Exception {
		if (controlPersis.buscarCancion(id) == null) {
			throw new Exception("No existe una canción con el id " + id + ".");
		}
		controlPersis.eliminarCancion(id);
	}

}
