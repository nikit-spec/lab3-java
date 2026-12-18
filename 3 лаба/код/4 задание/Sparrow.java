package ru.dianin.task4;

public final class Sparrow extends Bird {
    private final String song = "чырык";

    public Sparrow() {
        super("Воробей");
    }

    @Override
    public void sing() {
        System.out.println(song);
    }

    @Override
    public String toString() {
        return super.toString() + " (" + song + ")";
    }
}
