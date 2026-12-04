import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class Main {
    static String input;
    static int inputMaxRow = 0;
    static int inputMaxCol;
    public static void main() throws IOException {
        StringBuilder builder = new StringBuilder();
        for (String line : Files.readAllLines(Path.of("day-3/src/input.txt"))) {
            builder.append(line);
            inputMaxCol = line.length();
            inputMaxRow++;
        }

        input = builder.toString();

        System.out.println(part2() + part1());
    }


    private static int part1() {
        int count = 0;
        for (int i = 0; i < inputMaxRow; i++) {
            for (int j = 0; j < inputMaxCol; j++) {
                for (int k = j + 1; k < inputMaxCol; k++) {
                    if (getChar(i, j) == '#' & getChar(i, k) == '#') {
                        if (getChar(i + k - j, j) == '#' & getChar(i + k - j, k) == '#') {
                            count++;
                        }
                    }
                }

            }
        }
        return count;
    }


    private static int part2() {
        int count = 0;
        for (int i = 0; i < inputMaxRow; i++) {
            for (int j = 0; j < inputMaxCol; j++) {
                for (int k = i + 1; k < inputMaxRow; k++) {
                    for (int l = j + 1; l < inputMaxCol; l++) {
                        if (getChar(i, j) == '#' && getChar(k, l) == '#') {
                            if (getChar(k + l - j, l - k + i) == '#' &&
                            getChar(i + l - j, j - k + i) == '#') {
                                count++;
                            }
                        }
                    }
                }
            }
        }
        return count;
    }

    private static char getChar(int r, int c) {
        if (r > inputMaxRow - 1 || c > inputMaxCol - 1
        || r < 0 || c < 0) {
            return '.';
        }
        return input.charAt(r * inputMaxCol + c);
    }
}
