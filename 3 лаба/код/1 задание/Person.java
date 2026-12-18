package ru.dianin.task1;

public final class Person {
    private final Name name;
    private int height;
    private final Person father;

    public Person(String firstName, int height) {
        this(new Name(firstName), height, null);
    }

    public Person(String firstName, int height, Person father) {
        this(new Name(firstName), height, father);
    }

    public Person(Name name, int height) {
        this(name, height, null);
    }

    public Person(Name name, int height, Person father) {
        if (name == null) {
            throw new IllegalArgumentException("Укажите имя.");
        }
        this.father = father;
        this.name = father == null ? name : name.withFather(father.name);
        setHeight(height);
    }

    public Name getName() {
        return name;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        if (height < 1 || height > 500) {
            throw new IllegalArgumentException("Рост должен быть от 1 до 500 см.");
        }
        this.height = height;
    }

    public Person getFather() {
        return father;
    }

    @Override
    public String toString() {
        return name + ", " + height;
    }
}
