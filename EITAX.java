package UNITTEST;

import java.util.Scanner;

public class EITAX {

    private static final long PERSONAL_EXEMPTION = 9_000_000L;
    private static final long[] TAX_LIMITS = { 
        5_000_000L, 10_000_000L, 18_000_000L, 32_000_000L, 52_000_000L, 80_000_000L, Long.MAX_VALUE 
    };
    private static final double[] TAX_RATES = { 5, 10, 15, 20, 25, 30, 35 };

    public static long readIncome() {
        Scanner sc = new Scanner(System.in);
        long salary = sc.nextLong();
        return salary;
    }

    public static long calculateTaxableIncome(long salary) {
        long taxableIncome = salary - PERSONAL_EXEMPTION;
        return Math.max(0, taxableIncome);
    }

    public static long calculateTaxAmount(long taxableIncome) {
        long totalTax = 0;
        long prevLimit = 0;
        
        for (int i = 0; i < TAX_LIMITS.length; i++) {
            if (taxableIncome > prevLimit) {
                long currentLimit = TAX_LIMITS[i];
                long taxableInTier = Math.min(taxableIncome, currentLimit) - prevLimit;
                totalTax += taxableInTier * TAX_RATES[i] / 100;
                prevLimit = currentLimit;

                if (taxableIncome <= prevLimit) {
                    break;
                }
            }
        }
        return totalTax;
    }

    public static void printResult(long taxAmount) {
        System.out.println(taxAmount);
    }

    public static void main(String[] args) {
        long salary = readIncome();
        long taxableIncome = calculateTaxableIncome(salary);
        
        if (taxableIncome <= 0) {
            printResult(0);
            return;
        }

        long totalTax = calculateTaxAmount(taxableIncome);
        printResult(totalTax);
    }
}

