/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.softcontrol.web;

/**
 *
 * @author Dell
 */
import com.softcontrol.bd.ContabilidadDAO;
import com.softcontrol.modelo.Licencia;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ContabilidadServlet")
public class ContabilidadServlet extends HttpServlet {
    
    private final ContabilidadDAO dao = new ContabilidadDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Cargar y mostrar la lista de licencias (simulando cargarLicencias())
        List<Licencia> listaLicencias = dao.listarLicencias();
        
        // Poner la lista en el request para que el JSP la muestre
        request.setAttribute("listaLicencias", listaLicencias);
        
        // Redireccionar al JSP principal
        request.getRequestDispatcher("administrar.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Lógica de POST (ej. para actualizar valores o consultar, si se implementa más tarde)
        // Por ahora, solo refrescamos la vista
        doGet(request, response); 
    }
}