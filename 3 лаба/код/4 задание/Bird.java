package ru.dianin.task4;

public abstract class Bird {
    private final String species;

    protected Bird(String species) {
        this.species = species;
    }

    public abstract void sing();

    @Override
    public String toString() {
        return species;
    }
}
