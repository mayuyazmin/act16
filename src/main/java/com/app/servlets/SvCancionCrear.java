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

@WebServlet(name = "SvCancionCrear", urlPatterns = { "/SvCancionCrear" })
public class SvCancionCrear extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private transient ControladoraLogica control = new ControladoraLogica();

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			// 1) Leer los datos del formulario (siempre llegan como texto)
			String titulo = request.getParameter("titulo");

			// 2) Convertir duración y año a número. Si es "abc", falla acá.
			float duracion = Float.parseFloat(request.getParameter("duracion"));
			int anio = Integer.parseInt(request.getParameter("anio"));

			// 3) Armar la canción y darla de alta (la lógica valida las reglas)
			Cancion can = new Cancion(titulo, duracion, anio);
			control.crearCancion(can);

			// 4) Todo bien: volver al listado
			response.sendRedirect("SvCancionListar");

		} catch (NumberFormatException e) {
			// La duración o el año no eran números
			String msg = URLEncoder.encode("La duración y el año deben ser números", StandardCharsets.UTF_8);
			response.sendRedirect("SvCancionListar?error=" + msg);

		} catch (Exception e) {
			// Una regla de negocio falló (por ejemplo, título vacío)
			String texto = e.getMessage();
			if (texto == null) {
				texto = "Ocurrió un error inesperado";
			}
			String msg = URLEncoder.encode(texto, StandardCharsets.UTF_8);
			response.sendRedirect("SvCancionListar?error=" + msg);
		}
	}
}