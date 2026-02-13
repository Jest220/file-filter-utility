package ru.jest220.filter;

public class StringStatistics implements Statistics<String> {

    private long count = 0;
    private Integer minLength = null;
    private Integer maxLength = null;

    @Override
    public void add(String value) {
        count++;
        int len = value.length();
        if (minLength == null || len < minLength) minLength = len;
        if (maxLength == null || len > maxLength) maxLength = len;
    }

    @Override
    public void printShort() {
        System.out.println("Strings count: " + count);
    }

    @Override
    public void printFull() {
        if (count == 0) return;
        System.out.println("Strings:");
        System.out.println(" count = " + count);
        System.out.println(" shortest length = " + minLength);
        System.out.println(" longest length = " + maxLength);
    }
}
