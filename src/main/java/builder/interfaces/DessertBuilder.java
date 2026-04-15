package builder.interfaces;

import builder.model.Menu;

public interface DessertBuilder {

    DrinkBuilder withDrink(String drink);
    Menu build();

}
