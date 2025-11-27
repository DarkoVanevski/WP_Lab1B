package mk.ukim.finki.wp.lab1b_practice_again.service;

import mk.ukim.finki.wp.lab1b_practice_again.model.Chef;
import mk.ukim.finki.wp.lab1b_practice_again.model.Dish;
import mk.ukim.finki.wp.lab1b_practice_again.repository.ChefRepository;
import mk.ukim.finki.wp.lab1b_practice_again.repository.DishRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ChefServiceImpl implements ChefService{
    public final ChefRepository chefRepository;
    public final DishRepository dishRepository;

    public ChefServiceImpl(ChefRepository chefRepository, DishRepository dishRepository) {
        this.chefRepository = chefRepository;
        this.dishRepository = dishRepository;
    }

    @Override
    public List<Chef> listChefs() {
        return chefRepository.findAll();
    }

    @Override
    public Optional<Chef> findById(Long id) {
        return chefRepository.findById(id);
    }

    @Override
    public Chef addDishToChef(Long chefId, String dishId) {
        Chef chef = chefRepository.findById(chefId).orElseThrow();
        Dish dish = dishRepository.findByDishId(dishId).orElseThrow();

        if(chef != null && dish !=null){
            chef.getDishes().add(dish);
            chefRepository.save(chef);
        }
        return chef;
    }
}
