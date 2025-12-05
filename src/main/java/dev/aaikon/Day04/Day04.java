package dev.aaikon.Day04;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Day04 {

    public static int PartOne() throws IOException {

        List<String> rows = Files.readAllLines(Paths.get("./src/main/java/dev/aaikon/day04/input.txt"));

        Character[][] matrix = new Character[rows.getFirst().length()][rows.size()];

        for (int y = 0; y < rows.size(); y++) {
            for (int x = 0; x < rows.getFirst().length(); x++) {
                matrix[x][y] = rows.get(y).charAt(x);
            }
        }

        int accessableCount = 0;
        int prevAccessableCount = 0;

        while (true) {
            for (int y = 0; y < rows.size(); y++) {
                for (int x = 0; x < rows.getFirst().length(); x++) {
                    System.out.print(matrix[x][y]);

                    if (matrix[x][y] == '.') continue;

                    int neighbours = 0;

                    loop:
                    for (int i = -1; i <= 1; i++) {
                        for (int j = -1; j <= 1; j++) {
                            if (i == 0 && j == 0) continue;
                            try {
                                if (matrix[x + j][y + i] == '@' || matrix[x + j][y + i] == 'x') {
                                    neighbours++;
                                }
                            } catch (IndexOutOfBoundsException _) { continue; }
                            if (neighbours >= 4) break loop;
                        }
                    }

                    if (neighbours < 4) {
                        matrix[x][y] = 'x';
                        accessableCount++;
                    }

                }
                System.out.println("");
            }

            if (accessableCount == prevAccessableCount) break;
            prevAccessableCount = accessableCount;

            // Remove x's
            for (int y = 0; y < rows.size(); y++) {
                for (int x = 0; x < rows.getFirst().length(); x++) {
                    if (matrix[x][y] == 'x') matrix[x][y] = '.';
                }
            }
        }

        return accessableCount;
    }
}
