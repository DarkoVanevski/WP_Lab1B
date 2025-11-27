package mk.ukim.finki.wp.lab1b_practice_again.service;

import mk.ukim.finki.wp.lab1b_practice_again.model.Dish;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DishService {
    List<Dish> listDishes();
    Dish findByDishId(String dishId);
}