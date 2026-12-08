package Week13;

import java.io.*;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'connectedCell' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts 2D_INTEGER_ARRAY matrix as parameter.
     */

    public static int connectedCell(List<List<Integer>> matrix, int n, int m) {
        // Write your code here
        int maxArea = 0;
        int[] x = {-1,0,1,1,1,0,-1,-1};
        int[] y = {-1,-1,-1,0,1,1,1,0};

        int[] RowQueue = new int[n * m];
        int[] ColQueue = new int[n * m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (matrix.get(i).get(j) == 1) {
                    int area = 1;
                    int head = 0;
                    int tail = 0;
                    RowQueue[tail] = i;
                    ColQueue[tail] = j;
                    matrix.get(i).set(j,0);
                    tail++;
                    while (head != tail) {
                        int currentRow = RowQueue[head];
                        int currentCol = ColQueue[head];
                        for (int k = 0; k < 8; k++) {
                            int neighborRow = currentRow + x[k];
                            int neighborCol = currentCol + y[k];

                            if (inRange(neighborRow, 0, n - 1) && inRange(neighborCol, 0, m - 1)) {
                                if (matrix.get(neighborRow).get(neighborCol) == 1) {
                                    matrix.get(neighborRow).set(neighborCol, 0);
                                    RowQueue[tail] = neighborRow;
                                    ColQueue[tail] = neighborCol;
                                    tail++;
                                    area++;
                                }
                            }
                        }
                        head++;
                    }
                    if (area > maxArea) maxArea = area;

                }
            }
        }

        return maxArea;
    }
    public static boolean inRange(int x, int left, int right) {
        if (left <= x && x <= right) return true;
        else return false;
    }

}

public class BFS_Area {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        int m = Integer.parseInt(bufferedReader.readLine().trim());

        List<List<Integer>> matrix = new ArrayList<>();

        IntStream.range(0, n).forEach(i -> {
            try {
                matrix.add(
                        Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                                .map(Integer::parseInt)
                                .collect(toList())
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        int result = Result.connectedCell(matrix, n, m);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
