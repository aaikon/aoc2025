package dev.aaikon.day01;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

public class Day01 {

    public static int partOne() throws IOException {

        AtomicInteger dial = new AtomicInteger(50);
        AtomicInteger password = new AtomicInteger(0);

        try (Stream<String> stream = Files.lines(Paths.get("./src/main/java/dev/aaikon/day01/input.txt"))) {

            stream.forEach(rotation -> {
                String dir = rotation.substring(0, 1);
                int amount = Integer.parseInt(rotation.substring(1));
                int i = dir.equals("R") ? dial.get() + amount : dial.get() - amount;
                dial.set(Math.floorMod(i, 100));
                if (i % 100 == 0) password.set(password.get() + 1);
            });
        }
        return password.get();
    }

    public static int partTwo() throws IOException {

        AtomicInteger dial = new AtomicInteger(50);
        AtomicInteger password = new AtomicInteger(0);

        try (Stream<String> stream = Files.lines(Paths.get("./src/main/java/dev/aaikon/day01/input.txt"))) {

            stream.forEach(rotation -> {
                String dir = rotation.substring(0, 1);
                int amount = Integer.parseInt(rotation.substring(1));

                if (dir.equals("R")) {
                    for (int i = 0; i < amount; i++) {
                        dial.set(dial.get() + 1);
                        if (dial.get() == 100) dial.set(0);
                        if (dial.get() == 0) password.set(password.get() + 1);
                    }
                } else {
                    for (int i = 0; i < amount; i++) {
                        dial.set(dial.get() - 1);
                        if (dial.get() == -1) dial.set(99);
                        if (dial.get() == 0) password.set(password.get() + 1);
                    }
                }

                /*
                if (dir.equals("R")) {
                    int i = dial.get() + amount;
                    dial.set(Math.floorMod(i, 100));
                    password.set(password.get() + Math.floorDiv(i, 100));
                } else {
                    int i = dial.get() - amount;
                    dial.set(Math.floorMod(i, 100));
                    password.set(password.get() - Math.floorDiv(i, 100));
                }
                */
            });
        }
        return password.get();
    }
}