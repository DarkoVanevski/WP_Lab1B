package mk.ukim.finki.wp.lab1b_practice_again.repository;

import mk.ukim.finki.wp.lab1b_practice_again.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab1b_practice_again.model.Dish;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryDishRepository implements DishRepository {
    @Override
    public List<Dish> findAll() {
        return DataHolder.dishes;
    }

    @Override
    public Optional<Dish> findByDishId(String dishId) {
        return DataHolder.dishes.stream().filter(dish -> dish.getDishId().equals(dishId)).findFirst();
    }
}
