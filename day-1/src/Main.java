import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

class Main {


    public static void main() throws IOException {
        List<String> input = Files.readAllLines(Path.of("day-1/src/input.txt"));
        System.out.println(part2(input));
    }

    private static int part1(List<String> input) {
        int[] arr = new int[1000];
        for (String line : input) {
            int num = Integer.parseInt(line);
            arr[num]++;
        }
        int result = 1;
        for (int j = 0; j < 3; j++) {
            int index = 0;
            int max = arr[0];
            for (int i = 0; i < 1000; i++) {
                if (arr[i] > max) {
                    index = i;
                    max = arr[i];
                }
            }
            arr[index] = 0;
            result = result * index;
        }
        return result;
    }

    private static int part2(List<String> input) {
        int[] arr = new int[1000];
        for (String line : input) {
            int num = Integer.parseInt(line);
            arr[num]++;
        }
        int result = 1;
        for (int i = 0; i < 1000; i++) {
            if (arr[i] == 1) {
                result *= i;
            }
        }
        for (int i = 0; i < 1000; i++) {
            if (arr[i] == 2) {
                result *= i;
            }
        }
        return result;
    }

}
