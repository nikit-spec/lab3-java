package ru.dianin.task2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class Secret {
    private final String keeper;
    private final String text;
    private final List<Secret> chain;
    private final int index;

    public Secret(String keeper, String text) {
        if (text == null) {
            throw new IllegalArgumentException("Укажите текст секрета.");
        }
        this.keeper = checkKeeper(keeper);
        this.text = text;
        this.chain = new ArrayList<>();
        this.index = 0;
        chain.add(this);
    }

    public Secret(Secret previous, String keeper) {
        if (previous == null) {
            throw new IllegalArgumentException("Укажите предыдущего хранителя.");
        }
        if (previous.countAfter() != 0) {
            throw new IllegalStateException("Этот хранитель уже передал секрет.");
        }
        this.keeper = checkKeeper(keeper);
        this.chain = previous.chain;
        this.index = chain.size();
        System.out.println(previous.keeper + " сказал что " + previous.text);
        this.text = addRandomLetters(previous.text);
        chain.add(this);
    }

    public int getNumber() {
        return index + 1;
    }

    public int countAfter() {
        return chain.size() - index - 1;
    }

    public String getKeeper(int offset) {
        return keeperAtOffset(offset).keeper;
    }

    public int lengthDifference(int offset) {
        String otherText = keeperAtOffset(offset).text;
        return Math.abs(length(text) - length(otherText));
    }

    private Secret keeperAtOffset(int offset) {
        int position = index + offset;
        if (position < 0 || position >= chain.size()) {
            throw new IllegalArgumentException("По такому смещению хранителя нет.");
        }
        return chain.get(position);
    }

    private static String checkKeeper(String keeper) {
        if (keeper == null || keeper.isBlank()) {
            throw new IllegalArgumentException("Укажите имя хранителя.");
        }
        return keeper.strip();
    }

    private static int length(String value) {
        return value.codePointCount(0, value.length());
    }

    private static String addRandomLetters(String text) {
        Random random = new Random();
        int size = length(text);
        int count = random.nextInt(size / 10 + 1);
        StringBuilder result = new StringBuilder(text);
        for (int i = 0; i < count; i++) {
            int position = random.nextInt(size + i + 1);
            int index = result.offsetByCodePoints(0, position);
            char letter = (char) ('а' + random.nextInt(32));
            result.insert(index, letter);
        }
        return result.toString();
    }

    @Override
    public String toString() {
        return keeper + ": это секрет!";
    }
}
