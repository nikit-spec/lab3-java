package ru.dianin.task4;

public final class Cuckoo extends Bird {
    private final int maxRepeats = 10;

    public Cuckoo() {
        super("Кукушка");
    }

    @Override
    public void sing() {
        int repeats = 1 + (int) (Math.random() * maxRepeats);
        for (int i = 0; i < repeats; i++) {
            System.out.println("ку-ку");
        }
    }

    @Override
    public String toString() {
        return super.toString() + " (от 1 до " + maxRepeats + " повторов)";
    }
}
