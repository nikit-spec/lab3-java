package ru.dianin.task4;

public final class Parrot extends Bird {
    private final String text;

    public Parrot(String text) {
        super("Попугай");
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Введите текст для попугая.");
        }
        this.text = text;
    }

    @Override
    public void sing() {
        int length = text.codePointCount(0, text.length());
        int count = 1 + (int) (Math.random() * length);
        int end = text.offsetByCodePoints(0, count);
        System.out.println(text.substring(0, end));
    }

    @Override
    public String toString() {
        return super.toString() + " (символов: " + text.codePointCount(0, text.length()) + ")";
    }
}
