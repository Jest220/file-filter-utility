package ru.jest220.filter;

public interface Statistics<T> {

    void add(T value);
    void printShort();
    void printFull();
}
