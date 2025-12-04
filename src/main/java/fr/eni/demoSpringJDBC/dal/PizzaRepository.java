package fr.eni.demoSpringJDBC.dal;

import fr.eni.demoSpringJDBC.bo.Pizza;

import java.util.List;
import java.util.Optional;

public interface PizzaRepository {

    public List<Pizza> findAllPizzas();

    Pizza findPizzaById(int id);
}
