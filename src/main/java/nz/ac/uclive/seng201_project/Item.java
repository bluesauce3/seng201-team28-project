package nz.ac.uclive.seng201_project;

public abstract class Item {
    private final String name;

    Item(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void use(Adventurer adventurer);
}
