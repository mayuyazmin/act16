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
import java.util.Calendar;
import java.util.Date;

@WebServlet(name = "SvArtistaCrear", urlPatterns = { "/SvArtistaCrear" })
public class SvArtistaCrear extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private transient ControladoraLogica control = new ControladoraLogica();

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			// 1) Leer los datos del formulario (siempre llegan como texto)
			String nombre = request.getParameter("nombre");
			String generoMusical = request.getParameter("generoMusical");
			String nacionalidad = request.getParameter("nacionalidad");

			// 2) Convertir la edad a número. Si es "abc", falla acá.
			int edad = Integer.parseInt(request.getParameter("edad"));

			// 3) La lógica pide fecha de nacimiento: la calculamos a partir de la edad
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.YEAR, -edad);
			Date fechaNacimiento = cal.getTime();

			// 4) Armar el artista y darlo de alta (la lógica valida las reglas)
			Artista art = new Artista(nombre, generoMusical, nacionalidad, edad, fechaNacimiento);
			control.crearArtista(art);

			// 5) Todo bien: volver al listado
			response.sendRedirect("SvArtistaListar");

		} catch (NumberFormatException e) {
			// La edad no era un número
			String msg = URLEncoder.encode("La edad debe ser un número", StandardCharsets.UTF_8);
			response.sendRedirect("SvArtistaListar?error=" + msg);

		} catch (Exception e) {
			// Una regla de negocio falló (por ejemplo, nombre vacío)
			String texto = e.getMessage();
			if (texto == null) {
				texto = "Ocurrió un error inesperado";
			}
			String msg = URLEncoder.encode(texto, StandardCharsets.UTF_8);
			response.sendRedirect("SvArtistaListar?error=" + msg);
		}
	}
}