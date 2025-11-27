package mk.ukim.finki.wp.lab1b_practice_again.service;

import mk.ukim.finki.wp.lab1b_practice_again.model.Chef;
import mk.ukim.finki.wp.lab1b_practice_again.model.Dish;
import mk.ukim.finki.wp.lab1b_practice_again.repository.ChefRepository;
import mk.ukim.finki.wp.lab1b_practice_again.repository.DishRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class DishServiceImpl implements DishService{
    public final DishRepository dishRepository;
    private final ChefRepository chefRepository;

    public DishServiceImpl(DishRepository dishRepository, ChefRepository chefRepository) {
        this.dishRepository = dishRepository;
        this.chefRepository = chefRepository;
    }

    @Override
    public List<Dish> listDishes() {
        return dishRepository.findAll();
    }

    @Override
    public Dish findByDishId(String dishId) {
        return dishRepository.findByDishId(dishId).orElseThrow();
    }

    @Override
    public Dish findById(Long id) {
        return dishRepository.findById(id).orElseThrow();
    }

    @Override
    public Dish create(String dishId, String name, String cuisine, int preparationTime) {
        Dish dish = new Dish((long)(Math.random()*1000),dishId,name,cuisine,preparationTime);
        return dishRepository.save(dish);
    }

    @Override
    public Dish update(Long id, String dishId, String name, String cuisine, int preparationTime) {
        Dish dish = findById(id);
        dish.setDishId(dishId);
        dish.setName(name);
        dish.setCuisine(cuisine);
        dish.setPreparationTime(preparationTime);
        return dishRepository.save(dish);
    }

    @Override
    public void delete(Long id) {
        List<Chef> allChefs = new ArrayList<>(chefRepository.findAll());
        for(Chef chef : allChefs){
            chef.getDishes().removeIf(dish -> dish.getId().equals(id));
            chefRepository.save(chef);
        }
        dishRepository.deleteById(id);
    }

}
