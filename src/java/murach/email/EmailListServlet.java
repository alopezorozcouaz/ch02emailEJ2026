/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package murach.email;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import murach.business.User;
import murach.data.UserDB;

/**
 *
 * @author alopezorozco
 */
public class EmailListServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException{
        
        String url = "/index.html";
        
        // get current action
        String action = request.getParameter("action");
        
        if (action == null){
            action = "join"; // default action
        }
        
        // perform action and set URL to appropiate page
        if (action.equals("join")){
            url = "/index.html";
        }else if (action.equals("add")){
            // getParameters from the request
            request.setCharacterEncoding("UTF-8");
            
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            
            // store data in User Object and save User Object in database
            User user = new User(firstName, lastName, email);
            int result = (int) UserDB.insert(user);
            
            // si resultado es mayor que 0 e realizó con éxito la operación
            if (result>0){
                request.setAttribute("mensaje", "El usuario fue dado de alta en la bd");
                request.setAttribute("user", user);
                url = "/thanks.jsp";
            }else{
                request.setAttribute("mensaje", "Hubo un problema al querer "
                        + "guardar la información en la base de datos");
                
                request.setAttribute("error", murach.data.Error.descripcion);
                url = "/error.jsp";
            }
        }
        
        // forward request and response object to specified URL
        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
        
        
    }
    
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response) throws ServletException, IOException{
        doPost(request, response);
    }

}
