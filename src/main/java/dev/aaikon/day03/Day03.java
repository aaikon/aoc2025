package dev.aaikon.day03;

import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Day03 {

    public static int PartOne() throws IOException {

        int joltage = 0;

        List<String> banks = Files.readAllLines(Paths.get("./src/main/java/dev/aaikon/day03/input.txt"));

        for (String bank : banks) {
            int largest = Integer.MIN_VALUE;
            for (int i = 0; i < bank.length() - 1; i++) {
                for (int j = i+1; j < bank.length(); j++) {
                    int h = Integer.parseInt(Character.toString(bank.charAt(i)) + Character.toString(bank.charAt(j)));
                    if (h > largest) largest = h;
                }
            }
            joltage += largest;
        }

        return joltage;
    }

    public static int PartTwo() throws IOException {

        int joltage = 0;

        List<String> banks = Files.readAllLines(Paths.get("./src/main/java/dev/aaikon/day03/input.txt"));

        for (String bank : banks) {
            BigInteger i = recursivePointerSearch(12, 0, bank);
            joltage += i.longValue();
        }

        return joltage;
    }

    private static BigInteger recursivePointerSearch(int pointers, int start, String s) {

        if (pointers == 0) return BigInteger.ZERO;

        BigInteger largest = BigInteger.valueOf(Long.MIN_VALUE);

        for (int i = start; i <= s.length() - pointers; i++) {

            BigInteger right = recursivePointerSearch(pointers - 1, i + 1, s);

            int digit = s.charAt(i) - '0';

            BigInteger factor = BigInteger.TEN.pow(right.equals(BigInteger.ZERO) ? 0 : right.toString().length());
            BigInteger n = BigInteger.valueOf(digit).multiply(factor).add(right);

            if (n.compareTo(largest) > 0)
                largest = n;
        }

        return largest;
    }
}
