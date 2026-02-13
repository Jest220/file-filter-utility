package ru.jest220.filter;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;

public class IntegerStatistics implements Statistics<BigInteger> {

    private long count = 0;
    private BigInteger min;
    private BigInteger max;
    private BigInteger sum = BigInteger.ZERO;

    @Override
    public void add(BigInteger value) {
        count++;
        if (min == null || value.compareTo(min) < 0) min = value;
        if (max == null || value.compareTo(max) > 0) max = value;
        sum = sum.add(value);
    }

    @Override
    public void printShort() {
        System.out.println("Integers count: " + count);
    }

    @Override
    public void printFull() {
        if (count == 0) return;
        System.out.println("Integers:");
        System.out.println(" count = " + count);
        System.out.println(" min = " + min);
        System.out.println(" max = " + max);
        System.out.println(" sum = " + sum);
        BigDecimal avg = new BigDecimal(sum)
                .divide(BigDecimal.valueOf(count), MathContext.DECIMAL128);
        System.out.println(" avg = " + avg);
    }
}
