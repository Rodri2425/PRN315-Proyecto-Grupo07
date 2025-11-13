/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.softcontrol.web;

/**
 *
 * @author Dell
 */
import com.softcontrol.bd.ValorLibrosDAO;
import com.softcontrol.modelo.ValorLibros;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ValorLibrosServlet")
public class ValorLibrosServlet extends HttpServlet {
    
    private final ValorLibrosDAO dao = new ValorLibrosDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Mostrar la pantalla del formulario de consulta
        request.getRequestDispatcher("valorLibros.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idLicenciaStr = request.getParameter("idLicencia");
        String mensaje = null;
        ValorLibros vl = null;

        try {
            int idLicencia = Integer.parseInt(idLicenciaStr);
            
            vl = dao.calcularValorLibros(idLicencia);
            
            if (vl == null) {
                mensaje = "La licencia con ID " + idLicencia + " no existe o hubo un error de BD.";
            } else if (vl.getAmortizacionesAcumuladas() == 0) {
                 mensaje = "Licencia encontrada. No hay amortizaciones acumuladas registradas aún.";
            } else {
                 mensaje = "Cálculo de Valor en Libros exitoso.";
            }

        } catch (NumberFormatException e) {
            mensaje = "Ingrese un ID de licencia válido (número entero).";
        } catch (Exception e) {
            mensaje = "Error inesperado al procesar la solicitud.";
            e.printStackTrace();
        }
        
        // Guardar resultados y mensaje en el request
        request.setAttribute("resultadoVL", vl);
        request.setAttribute("mensaje", mensaje);
        request.setAttribute("idLicenciaActual", idLicenciaStr);

        // Reenviar a la misma página JSP para mostrar el formulario y los resultados
        request.getRequestDispatcher("valorLibros.jsp").forward(request, response);
    }
}