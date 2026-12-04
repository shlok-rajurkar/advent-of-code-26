import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class Main {
    public static void main() throws IOException {
        String input = Files.readAllLines(Path.of("day-2/src/input.txt")).getFirst();
        System.out.println(part2(input));
    }



    public static int part1(String input) {
        int result = 0;
        int i = 0;
        while (i < input.length() - 1) {
            result += getDistance(input.charAt(i), input.charAt(i+1));
            i++;
        }
        return result;
    }

    private static int getDistance(int from, int to) {
        if (from == to) {
            return 6;
        }
        switch (from) {
            case 'r':
                switch (to) {
                    case 'o': return 1;
                    case 'y': return 2;
                    case 'g': return 3;
                    case 'b': return 4;
                    case 'v': return 5;
                };
            case 'o':
                switch (to) {
                    case 'r': return 5;
                    case 'y': return 1;
                    case 'g': return 2;
                    case 'b': return 3;
                    case 'v': return 4;
                };
            case 'y':
                switch (to) {
                    case 'r': return 4;
                    case 'o': return 5;
                    case 'g': return 1;
                    case 'b': return 2;
                    case 'v': return 3;
                };
            case 'g':
                switch (to) {
                    case 'r': return 3;
                    case 'o': return 4;
                    case 'y': return 5;
                    case 'b': return 1;
                    case 'v': return 2;
                };
            case 'b':
                switch (to) {
                    case 'r': return 2;
                    case 'o': return 3;
                    case 'y': return 4;
                    case 'g': return 5;
                    case 'v': return 1;
                };
            case 'v':
                switch (to) {
                    case 'r': return 1;
                    case 'o': return 2;
                    case 'y': return 3;
                    case 'g': return 4;
                    case 'b': return 5;
                };
        }
        return 0;
    }

    public static int part2(String input) {
        return (input.length() - 5) * 6 + 25;
    }
}
