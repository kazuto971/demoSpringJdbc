package fr.eni.demoSpringJDBC.dal;

import fr.eni.demoSpringJDBC.bo.Pizza;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class PizzaRepositoryImplTest {
    @Autowired
    private PizzaRepository pizzaRepository;

    @Test
    @DisplayName("test findAllPiszza cas plusieurs pizza existent ")
    public void testFindAllPizzasCasPlusieursPizzas() {
        //AAA
        //Arrange: preparation du test

        //Act: appel de la method a tester
        List<Pizza> pizzas = pizzaRepository.findAllPizzas();

        //Assert: verification du resultat du Act
        assertNotNull(pizzas);
        assertEquals(3, pizzas.size());
    }

    @Test
    @DisplayName("test findPiszzaById cas l'id existe ")
    public void testFindPizzaCasIdExiste() {
        //AAA
        //Arrange: preparation du test
        int id = 2;
        //Act: appel de la method a tester
        Pizza pizza = pizzaRepository.findPizzaById(id);

        //Assert: verification du resultat du Act
        assertNotNull(pizza);
        assertEquals(id, pizza.getId());
        assertEquals("DELLA NONA", pizza.getNom());
    }
}
