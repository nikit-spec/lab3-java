package ru.dianin.task5;

public final class ToyCat implements Meowing {
    private final String name;

    public ToyCat(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("У игрушки должно быть имя.");
        }
        this.name = name.strip();
    }

    @Override
    public void meow() {
        System.out.println(name + ": игрушечное мяу!");
    }

    @Override
    public String toString() {
        return "игрушка: " + name;
    }
}
