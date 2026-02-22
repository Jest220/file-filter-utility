package ru.jest220.filter;

import java.math.BigDecimal;
import java.math.MathContext;

public class FloatStatistics implements Statistics<BigDecimal> {

    private long count = 0;
    private BigDecimal min;
    private BigDecimal max;
    private BigDecimal sum = BigDecimal.ZERO;

    @Override
    public synchronized void add(BigDecimal value) {
        count++;
        if (min == null || value.compareTo(min) < 0) min = value;
        if (max == null || value.compareTo(max) > 0) max = value;
        sum = sum.add(value);
    }

    @Override
    public synchronized void printShort() {
        System.out.println("Floats count: " + count);
    }

    @Override
    public synchronized void printFull() {
        if (count == 0) return;
        System.out.println("Floats:");
        System.out.println(" count = " + count);
        System.out.println(" min = " + min);
        System.out.println(" max = " + max);
        System.out.println(" sum = " + sum);
        BigDecimal avg = sum.divide(BigDecimal.valueOf(count), MathContext.DECIMAL128);
        System.out.println(" avg = " + avg);
    }
}
