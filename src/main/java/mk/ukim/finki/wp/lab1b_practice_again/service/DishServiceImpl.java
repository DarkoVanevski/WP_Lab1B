package mk.ukim.finki.wp.lab1b_practice_again.service;

import mk.ukim.finki.wp.lab1b_practice_again.model.Dish;
import mk.ukim.finki.wp.lab1b_practice_again.repository.DishRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class DishServiceImpl implements DishService{
    public final DishRepository dishRepository;

    public DishServiceImpl(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }

    @Override
    public List<Dish> listDishes() {
        return dishRepository.findAll();
    }

    @Override
    public Dish findByDishId(String dishId) {
        return dishRepository.findByDishId(dishId).orElseThrow();
    }
}
