package builder.interfaces;

public interface StarterBuilder {

    StarterBuilder isVegan();
    StarterBuilder isGlutenFree();
    StarterBuilder withSupplement(String supplement);
    StarterBuilder withStarter(String starter);
    MainCourseBuilder withMainCourse(String mainCourse);

}
