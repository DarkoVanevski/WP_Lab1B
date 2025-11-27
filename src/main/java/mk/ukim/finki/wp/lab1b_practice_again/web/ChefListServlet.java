package mk.ukim.finki.wp.lab1b_practice_again.web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mk.ukim.finki.wp.lab1b_practice_again.model.Chef;
import mk.ukim.finki.wp.lab1b_practice_again.service.ChefService;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "chefListServlet", urlPatterns = "/listChefs")
public class ChefListServlet extends HttpServlet {
    public final ChefService chefService;
    public final SpringTemplateEngine springTemplateEngine;

    public ChefListServlet(ChefService chefService, SpringTemplateEngine springTemplateEngine) {
        this.chefService = chefService;
        this.springTemplateEngine = springTemplateEngine;
    }

    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        List<Chef> chefs = chefService.listChefs();
        WebContext context = new WebContext(JakartaServletWebApplication.buildApplication(req.getServletContext()).buildExchange(req, resp));
        context.setVariable("chefs",chefs);
        springTemplateEngine.process("listChefs.html",context,resp.getWriter());
    }
}
