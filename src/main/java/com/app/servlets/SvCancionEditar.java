package com.app.servlets;

import com.app.logica.Cancion;
import com.app.logica.ControladoraLogica;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet(name = "SvCancionEditar", urlPatterns = { "/SvCancionEditar" })
public class SvCancionEditar extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private transient ControladoraLogica control = new ControladoraLogica();

	// GET: busca la canción y muestra el formulario de edición.
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			int id = Integer.parseInt(request.getParameter("id"));
			Cancion can = control.buscarUnaCancion(id);
			if (can == null) {
				redirigirConError(response, "No existe una canción con el id " + id + ".");
				return;
			}
			request.setAttribute("cancion", can);
			request.getRequestDispatcher("/WEB-INF/vistas/editarCancion.jsp").forward(request, response);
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
			float duracion = Float.parseFloat(request.getParameter("duracion"));
			int anio = Integer.parseInt(request.getParameter("anio"));

			Cancion can = control.buscarUnaCancion(id);
			if (can == null) {
				redirigirConError(response, "No existe una canción con el id " + id + ".");
				return;
			}
			can.setTitulo(request.getParameter("titulo"));
			can.setDuracion(duracion);
			can.setAnio(anio);

			control.editarCancion(can);
			response.sendRedirect("SvCancionListar");
		} catch (NumberFormatException e) {
			redirigirConError(response, "El id, la duración y el año deben ser números.");
		} catch (Exception e) {
			redirigirConError(response, e.getMessage());
		}
	}

	private void redirigirConError(HttpServletResponse response, String mensaje) throws IOException {
		if (mensaje == null) {
			mensaje = "Ocurrió un error inesperado.";
		}
		response.sendRedirect("SvCancionListar?error=" + URLEncoder.encode(mensaje, StandardCharsets.UTF_8));
	}
}
