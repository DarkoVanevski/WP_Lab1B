package mk.ukim.finki.wp.lab1b_practice_again.service;

import mk.ukim.finki.wp.lab1b_practice_again.model.Chef;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface ChefService {
    List<Chef> listChefs();
    Optional<Chef> findById(Long id);
    Chef addDishToChef(Long chefId, String dishId);
}