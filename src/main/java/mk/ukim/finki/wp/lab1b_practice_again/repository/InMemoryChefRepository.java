package mk.ukim.finki.wp.lab1b_practice_again.repository;

import mk.ukim.finki.wp.lab1b_practice_again.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab1b_practice_again.model.Chef;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryChefRepository implements ChefRepository{
    @Override
    public List<Chef> findAll() {
        return DataHolder.chefs;
    }

    @Override
    public Optional<Chef> findById(Long id) {
        return DataHolder.chefs.stream().filter(chef -> chef.getId() == id).findFirst();
    }


    @Override
    public Chef save(Chef chef) {
        DataHolder.chefs.removeIf(c -> c.getId().equals(chef.getId()));
        DataHolder.chefs.add(chef);
        return chef;
    }
}
