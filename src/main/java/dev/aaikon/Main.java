package dev.aaikon;

import dev.aaikon.day01.Day01;
import dev.aaikon.day02.Day02;
import dev.aaikon.day03.Day03;
import dev.aaikon.Day04.Day04;

import java.io.IOException;

public class Main {
    static void main() {
        try {
            //System.out.println(Day01.partOne());
            //System.out.println(Day01.partTwo());
            //System.out.println("-----------------");
            //System.out.println(Day02.partOne());
            //System.out.println(Day02.partTwo());
            //System.out.println("-----------------");
            //System.out.println(Day03.PartOne());
            //System.out.println(Day03.PartTwo());
            //System.out.println("-----------------");
            System.out.println(Day04.PartOne());
            //System.out.println(Day04.PartTwo());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
