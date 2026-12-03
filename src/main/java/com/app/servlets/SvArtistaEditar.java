package com.app.servlets;

import com.app.logica.Artista;
import com.app.logica.ControladoraLogica;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet(name = "SvArtistaEditar", urlPatterns = { "/SvArtistaEditar" })
public class SvArtistaEditar extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private transient ControladoraLogica control = new ControladoraLogica();

	// GET: busca el artista y muestra el formulario de edición.
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			int id = Integer.parseInt(request.getParameter("id"));
			Artista art = control.buscarUnArtista(id);
			if (art == null) {
				redirigirConError(response, "No existe un artista con el id " + id + ".");
				return;
			}
			request.setAttribute("artista", art);
			request.getRequestDispatcher("/WEB-INF/vistas/editarArtista.jsp").forward(request, response);
		} catch (NumberFormatException e) {
			redirigirConError(response, "El id debe ser un número.");
		}
	}

	// POST: guarda los cambios y vuelve al listado.
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			int id = Integer.parseInt(request.getParameter("id"));
			int edad = Integer.parseInt(request.getParameter("edad"));

			// Traemos el artista existente para conservar los datos que el formulario no manda
			// (por ejemplo la fecha de nacimiento) y le cambiamos solo lo que viene del formulario.
			Artista art = control.buscarUnArtista(id);
			if (art == null) {
				redirigirConError(response, "No existe un artista con el id " + id + ".");
				return;
			}
			art.setNombre(request.getParameter("nombre"));
			art.setGeneroMusical(request.getParameter("generoMusical"));
			art.setNacionalidad(request.getParameter("nacionalidad"));
			art.setEdad(edad);

			control.editarArtista(art);
			response.sendRedirect("SvArtistaListar");
		} catch (NumberFormatException e) {
			redirigirConError(response, "El id y la edad deben ser números.");
		} catch (Exception e) {
			redirigirConError(response, e.getMessage());
		}
	}

	private void redirigirConError(HttpServletResponse response, String mensaje) throws IOException {
		if (mensaje == null) {
			mensaje = "Ocurrió un error inesperado.";
		}
		response.sendRedirect("SvArtistaListar?error=" + URLEncoder.encode(mensaje, StandardCharsets.UTF_8));
	}
}
