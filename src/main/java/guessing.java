/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author janha
 */
@WebServlet(urlPatterns = {"/guessing"})
public class guessing extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         
        
        //create session
       HttpSession session = request.getSession();
       
       //get random number from session
       Integer randomNumber = (Integer)session.getAttribute("randomNumber");
       
       //generate random number only once
       if(randomNumber == null){
           Random random = new Random();
           randomNumber = random.nextInt(100)+1;
           
             session.setAttribute("randomNumber", randomNumber);
             session.setAttribute("attempts", 0);
       }
        //read user guess
        
//        int guess = Integer.parseInt(request.getParameter("guess"));
         String value = request.getParameter("guess");
System.out.println("Guess = " + value);

if (value == null) {
    response.getWriter().println("Parameter 'guess' is null");
    return;
}

int guess = Integer.parseInt(value);
        
        //get attempts
//        int attempts = Integer.parseInt(request.getParameter("attempts"));
//        attempts++;

// Get attempts from session
Integer attempts = (Integer) session.getAttribute("attempts");

if (attempts == null) {
    attempts = 0;
}

attempts++;

// Save updated attempts
session.setAttribute("attempts", attempts);
        
        //save attempts
        session.setAttribute("attempts", attempts);
        
        String message;
        
        if(guess > randomNumber){
            message = "Too High!";
        }else if(guess < randomNumber){
            message = "Too Low";
        } else{
            message = "Congratulations! You guessed correctly.";
            
            //start new game after winning
            session.removeAttribute("randomNumber");
            session.removeAttribute("attempts");
        }
        
        //send data to jsp
        request.setAttribute("message", message);
        request.setAttribute("attempts", attempts);
        
        request.getRequestDispatcher("result.jsp").forward(request, response);
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
