package org.example.demomvc.controlleur;

import java.io.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.example.demomvc.model.Imc;


public class HelloServlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello World!";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        response.setContentType("text/html");

        // Hello
        PrintWriter out = response.getWriter();
        double poid=Double.parseDouble(request.getParameter("poid"));
        double taille=Double.parseDouble(request.getParameter("taille"));
        String email=request.getParameter("email");
        Imc imc=new Imc(poid,taille);
        double rs=imc.calImc();
        request.setAttribute("rs",rs);
        if(rs<18.5){
            request.getRequestDispatcher("maigreur.jsp").forward(request,response);
        }
        if(rs>=18.5 && rs<24.9 ){
            request.getRequestDispatcher("normal.jsp").forward(request,response);
        }
        if(rs>=24.9 ){
            request.getRequestDispatcher("surpoids.jsp").forward(request,response);
        }

    }


    public void destroy() {
    }
}