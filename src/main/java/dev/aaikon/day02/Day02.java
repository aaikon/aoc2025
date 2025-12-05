package dev.aaikon.day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Day02 {

    public static long partOne() throws IOException {

        long sum = 0;
        String file = new String(Files.readAllBytes(Paths.get("./src/main/java/dev/aaikon/day02/input.txt")));
        String[] ranges = file.split(",");

        for (String range : ranges) {

            String[] startAndEnd = range.split("-");
            long start = Long.parseLong(startAndEnd[0]);
            long end = Long.parseLong(startAndEnd[1]);

            for (long i = start; i <= end; i++) {
                int middle = Long.toString(Math.abs(i)).length() / 2;
                long pow = (long) Math.pow(10, middle);
                long right = i % pow;
                long left = i / pow;
                if (right == left) sum += i;
            }
        }
        return sum;
    }

    public static long partTwo() throws IOException {

        long sum = 0;
        String file = new String(Files.readAllBytes(Paths.get("./src/main/java/dev/aaikon/day02/input.txt")));
        String[] ranges = file.split(",");

        for (String range : ranges) {

            String[] startAndEnd = range.split("-");
            long start = Long.parseLong(startAndEnd[0]);
            long end = Long.parseLong(startAndEnd[1]);

            for (long i = start; i <= end; i++) {
                for (int j = 1; j <= Long.toString(i).length() / 2; j++) {
                    if (uniformArray(splitStringIntoSubstrings(Long.toString(i), j))) {
                        sum += i;
                        break;
                    }
                }
            }
        }
        return sum;
    }

    private static String[] splitStringIntoSubstrings(String s, int substringSize) {
        if (s == null || substringSize <= 0) {
            return new String[0];
        }

        List<String> result = new ArrayList<>();
        int length = s.length();

        for (int i = 0; i < length; i += substringSize) {
            int end = Math.min(length, i + substringSize);
            result.add(s.substring(i, end));
        }

        return result.toArray(new String[0]);
    }

    private static boolean uniformArray(String[] arr) {
        for (String s : arr) {
            if (!s.equals(arr[0])) return false;
        }
        return true;
    }
}
