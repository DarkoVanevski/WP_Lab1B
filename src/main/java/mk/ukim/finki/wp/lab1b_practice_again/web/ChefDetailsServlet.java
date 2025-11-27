package mk.ukim.finki.wp.lab1b_practice_again.web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mk.ukim.finki.wp.lab1b_practice_again.model.Chef;
import mk.ukim.finki.wp.lab1b_practice_again.model.Dish;
import mk.ukim.finki.wp.lab1b_practice_again.service.ChefService;
import mk.ukim.finki.wp.lab1b_practice_again.service.DishService;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import javax.swing.*;
import java.io.IOException;

@WebServlet(name = "chefDetailsServlet", urlPatterns = "/chefDetails")
public class ChefDetailsServlet extends HttpServlet {
    public final ChefService chefService;
    public final DishService dishService;
    public final SpringTemplateEngine springTemplateEngine;


    public ChefDetailsServlet(ChefService chefService, DishService dishService, SpringTemplateEngine springTemplateEngine) {
        this.chefService = chefService;
        this.dishService = dishService;
        this.springTemplateEngine = springTemplateEngine;
    }
    public void doPost(HttpServletRequest request, HttpServletResponse resp) throws IOException {
        Long chefId = Long.valueOf(request.getParameter("chefId"));
        String dishId = request.getParameter("dishId");

        Chef updatedChef = chefService.addDishToChef(chefId, dishId);
        Dish dish = dishService.findByDishId(dishId);

        WebContext context = new WebContext(
                JakartaServletWebApplication.buildApplication(request.getServletContext())
                        .buildExchange(request, resp)
        );

        context.setVariable("chef", updatedChef);
        context.setVariable("dishes", updatedChef.getDishes());
        context.setVariable("dish", dish);

        springTemplateEngine.process("chefDetails.html", context, resp.getWriter());
    }

}


