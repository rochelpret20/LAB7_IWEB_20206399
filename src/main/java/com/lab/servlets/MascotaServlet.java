package com.lab.servlets;

import com.lab.beans.Mascota;
import com.lab.dao.DuenoDao;
import com.lab.dao.EspecieDao;
import com.lab.dao.MascotaDao;
import com.lab.dao.VeterinarioDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/inicio")
public class MascotaServlet extends HttpServlet {

    private final MascotaDao mascotaDao =
            new MascotaDao();

    private final EspecieDao especieDao =
            new EspecieDao();

    private final VeterinarioDao veterinarioDao =
            new VeterinarioDao();

    private final DuenoDao duenoDao =
            new DuenoDao();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action =
                request.getParameter("action");

        if (action == null) {

            String filtroEspecie =
                    request.getParameter("especieId");

            if (filtroEspecie != null
                    && !filtroEspecie.isEmpty()
                    && !filtroEspecie.equals("0")) {

                int especieId =
                        Integer.parseInt(filtroEspecie);

                request.setAttribute(
                        "listaMascotas",
                        mascotaDao.listarMascotasPorEspecie(
                                especieId));

                request.setAttribute(
                        "especieSeleccionada",
                        especieId);

            } else {

                request.setAttribute(
                        "listaMascotas",
                        mascotaDao.listarMascotas());

                request.setAttribute(
                        "especieSeleccionada",
                        0);
            }

            request.setAttribute(
                    "listaEspecies",
                    especieDao.listarEspecies());

            request.getRequestDispatcher(
                            "/inicio.jsp")
                    .forward(request, response);

            return;
        }

        switch (action) {

            case "nuevo":

                request.setAttribute(
                        "listaEspecies",
                        especieDao.listarEspecies());

                request.setAttribute(
                        "listaVeterinarios",
                        veterinarioDao.listarVeterinarios());

                request.setAttribute(
                        "listaDuenos",
                        duenoDao.listarDuenos());

                request.getRequestDispatcher(
                                "/mascotaForm.jsp")
                        .forward(request, response);

                break;

            case "borrar":

                int idBorrar =
                        Integer.parseInt(
                                request.getParameter("id"));

                mascotaDao.borrar(idBorrar);

                response.sendRedirect(
                        request.getContextPath()
                                + "/inicio");

                break;
        }
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Mascota mascota = new Mascota();

        mascota.setNombre(
                request.getParameter("nombre"));

        mascota.setEdad(
                Integer.parseInt(
                        request.getParameter("edad")));

        mascota.setPeso(
                new BigDecimal(
                        request.getParameter("peso")));

        mascota.setEspecieId(
                Integer.parseInt(
                        request.getParameter("especieId")));

        mascota.setVeterinarioId(
                Integer.parseInt(
                        request.getParameter("veterinarioId")));

        mascota.setDuenoId(
                Integer.parseInt(
                        request.getParameter("duenoId")));

        mascotaDao.crear(mascota);

        response.sendRedirect(
                request.getContextPath()
                        + "/inicio");
    }
}