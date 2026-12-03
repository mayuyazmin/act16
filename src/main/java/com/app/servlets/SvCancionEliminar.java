package com.app.servlets;

import com.app.logica.ControladoraLogica;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet(name = "SvCancionEliminar", urlPatterns = { "/SvCancionEliminar" })
public class SvCancionEliminar extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private transient ControladoraLogica control = new ControladoraLogica();

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			int id = Integer.parseInt(request.getParameter("id"));
			control.eliminarCancion(id);
			response.sendRedirect("SvCancionListar");
		} catch (NumberFormatException e) {
			redirigirConError(response, "El id debe ser un número.");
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
