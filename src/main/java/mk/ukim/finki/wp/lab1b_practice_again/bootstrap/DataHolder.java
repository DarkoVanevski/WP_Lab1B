package mk.ukim.finki.wp.lab1b_practice_again.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab1b_practice_again.model.Chef;
import mk.ukim.finki.wp.lab1b_practice_again.model.Dish;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {
    public static List<Chef> chefs = new ArrayList<>();
    public static List<Dish> dishes = new ArrayList<>();

    @PostConstruct
    public void init(){
        dishes.add(new Dish(1L,"1","Cordon Bleu","French",25));
        dishes.add(new Dish(2L,"2","Ramen","Japanese",15));
        dishes.add(new Dish(3L,"3","Tacos al Pastor","Mexican",12));
        dishes.add(new Dish(4L,"4","Butter Chicken","Indian",20));
        dishes.add(new Dish(5L,"5","Beef Wellington","British",30));


        chefs.add(new Chef(
                1L,
                "Gordon",
                "Ramsay",
                "British chef known for his fiery personality and Michelin-starred restaurants.",
                new ArrayList<>(List.of(dishes.get(0), dishes.get(4)))
        ));

        chefs.add(new Chef(
                2L,
                "Masaharu",
                "Morimoto",
                "Japanese Iron Chef famous for his creative fusion dishes.",
                new ArrayList<>(List.of(dishes.get(1)))
        ));

        chefs.add(new Chef(
                3L,
                "Clare",
                "Smyth",
                "First female British chef to hold three Michelin stars.",
                new ArrayList<>(List.of(dishes.get(4)))
        ));

        chefs.add(new Chef(
                4L,
                "Enrique",
                "Olvera",
                "Mexican chef celebrated for modernizing traditional Mexican cuisine.",
                new ArrayList<>(List.of(dishes.get(2)))
        ));

        chefs.add(new Chef(
                5L,
                "Sanjeev",
                "Kapoor",
                "Famous Indian chef, TV host, and restaurateur.",
                new ArrayList<>(List.of(dishes.get(3)))
        ));
    }
}