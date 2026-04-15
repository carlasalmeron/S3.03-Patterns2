package builder.model;

public class Menu {

    private String starter, mainCourse, dessert, coffee, drink, supplement;
    private boolean isVegan, isGlutenFree;

    public Menu() {
    }

    public String getStarter() {
        return starter;
    }

    public String getMainCourse() {
        return mainCourse;
    }

    public String getDessert() {
        return dessert;
    }

    public String getCoffee() {
        return coffee;
    }

    public String getDrink() {
        return drink;
    }

    public String getSupplement() {
        return supplement;
    }

    public boolean isVegan() {
        return isVegan;
    }

    public boolean isGlutenFree() {
        return isGlutenFree;
    }

    public void setStarter(String starter) {
        this.starter = starter;
    }

    public void setMainCourse(String mainCourse) {
        this.mainCourse = mainCourse;
    }

    public void setDessert(String dessert) {
        this.dessert = dessert;
    }

    public void setCoffee(String coffee) {
        this.coffee = coffee;
    }

    public void setDrink(String drink) {
        this.drink = drink;
    }

    public void setSupplement(String supplement) {
        this.supplement = supplement;
    }

    public void setGlutenFree(boolean glutenFree) {
        isGlutenFree = glutenFree;
    }

    public void setVegan(boolean vegan) {
        isVegan = vegan;
    }

    @Override
    public String toString() {
        return "Menú:\n" +
                " - Starter: " + (this.getStarter() != null ? this.getStarter()  : "No starter") + "\n" +
                " - Main Course: " + this.getMainCourse() + "\n" +
                " - Dessert: " + (this.getDessert() != null ? this.getDessert() : "No dessert") + "\n" +
                " - Drink: " + (this.getDrink() != null ? this.getDrink() : "No drink ordered") + "\n";

    }
}
