package net.senior.web;

import net.senior.bll.SeniorBLGateway;
import net.senior.common.bean.CityBean;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ListAllCitiesServlet extends HttpServlet {

    private final SeniorBLGateway seniorBLGateway =  new SeniorBLGateway();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        List<CityBean> allCities = seniorBLGateway.findAllCities();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title> List Of Cities</title>");
        out.println("</head>");
        out.println("<body>");

        for (CityBean cityBean : allCities) {
            out.println(cityBean.toString());
        }

        out.println("<h1> List Of Cities "+req.getContextPath()+"</h1>");
        out.println("</body>");
        out.println("</html>");
    }
}
