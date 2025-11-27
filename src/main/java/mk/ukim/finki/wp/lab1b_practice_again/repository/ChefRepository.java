package mk.ukim.finki.wp.lab1b_practice_again.repository;

import mk.ukim.finki.wp.lab1b_practice_again.model.Chef;

import java.util.List;
import java.util.Optional;

public interface ChefRepository {
    List<Chef> findAll();
    Optional<Chef> findById(Long id);
    Chef save(Chef chef);
}
