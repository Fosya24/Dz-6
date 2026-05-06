package ru.netology.stats;

import java.util.Arrays;

public class StatsService {

    public int sumSales(long[] sales) {
        return (int) Arrays.stream(sales).sum();
    }

    public int averageSales(long[] sales) {
        int count = sales.length;
        return sumSales(sales) / count;
    }

    public int peakSalesNumberMonth(long[] sales) {
        long month = sales[0];
        for (long money : sales) {
            if (money >= month) {
                month = money;
            }
        }
        return Arrays.binarySearch(sales, month) + 1;
    }

    public int minSales(long[] sales) {
        long min = sales[0];
        int minIndex = 0;
        for (int i = 1; i < sales.length; i++) {
            if (sales[i] < min) {
                min = sales[i];
                minIndex = i;
            }
        }
        return minIndex + 1;
    }

    public int monthLowSales(long[] sales) {
        int average = averageSales(sales);
        int count = 0;
        for (long money : sales)
            if (money < average) {
                count++;
            }
        return count;
    }

    public int monthHighSales(long[] sales) {
        int average = averageSales(sales);
        int count = 0;
        for (long money : sales)
            if (money > average) {
                count++;
            }
        return count;
    }
}