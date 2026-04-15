package builder;

import builder.interfaces.DessertBuilder;
import builder.interfaces.DrinkBuilder;
import builder.interfaces.MainCourseBuilder;
import builder.interfaces.StarterBuilder;
import builder.model.Menu;

public class MenuBuilder implements StarterBuilder, MainCourseBuilder, DessertBuilder, DrinkBuilder {

    private Menu menu = new Menu();

    @Override
    public StarterBuilder withStarter(String starter) {
        menu.setStarter(starter);
        return this;
    }

    @Override
    public MainCourseBuilder withMainCourse(String mainCourse) {
        menu.setMainCourse(mainCourse);
        return this;
    }

    @Override
    public MenuBuilder isVegan() {
        menu.setVegan(true);
        return this;
    }

    @Override
    public MenuBuilder isGlutenFree() {
        menu.setGlutenFree(true);
        return this;
    }

    @Override
    public MenuBuilder withSupplement(String supplement) {
        menu.setSupplement(supplement);
        return this;
    }

    @Override
    public DessertBuilder withDessert(String dessert) {
        menu.setDessert(dessert);
        return this;
    }

    @Override
    public MenuBuilder withCoffee(String coffee) {
        menu.setCoffee(coffee);
        return this;
    }

    @Override
    public DrinkBuilder withDrink(String drink) {
        menu.setDrink(drink);
        return this;
    }

    @Override
    public Menu build() {
        return menu;
    }
}
