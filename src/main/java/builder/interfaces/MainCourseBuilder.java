package builder.interfaces;

public interface MainCourseBuilder {

    MainCourseBuilder isVegan();
    MainCourseBuilder isGlutenFree();
    MainCourseBuilder withSupplement(String supplement);
    DessertBuilder withDessert(String dessert);
    DessertBuilder withCoffee(String coffee);
    DrinkBuilder withDrink(String drink);

}
