import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

  /*
   * Complete the 'shortestReach' function below.
   *
   * The function is expected to return an INTEGER_ARRAY.
   * The function accepts following parameters:
   *  1. INTEGER n
   *  2. 2D_INTEGER_ARRAY edges
   *  3. INTEGER s
   */

  public static List<Integer> shortestReach(int n, List<List<Integer>> edges, int s) {
    // Write your code here
    List<List<int[]>> adj = new ArrayList<>(n+1);
    for (int i = 0; i <= n; i++){
      adj.add(new ArrayList<>());
    }
    for (List<Integer> edge: edges){
      int u = edge.get(0);
      int v = edge.get(1);
      int w = edge.get(2);
      adj.get(u).add(new int[]{v, w});
      adj.get(v).add(new int[]{u, w});
    }
    long[] dist = new long[n+1];
    Arrays.fill(dist, Long.MAX_VALUE);
    dist[s] = 0;
    PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
    pq.offer(new long[]{0L, s});
    while (!pq.isEmpty()){
      long[] curr = pq.poll();
      long d = curr[0];
      int u = (int) curr[1];

      if (d > dist[u]) continue;

      for (int[] neighbor: adj.get(u)){
        int v = neighbor[0];
        int w = neighbor[1];
        long newDist = w + dist[u];
        if (newDist < dist[v]){
          dist[v] = newDist;
          pq.offer(new long[]{newDist, v});
        }
      }
    }
    List<Integer> result = new ArrayList<>();
    for (int i = 1; i <= n; i++){
      if (i == s) continue;
      result.add(dist[i] == Long.MAX_VALUE ? -1: (int) dist[i]);
    }
    return result;
  }

}

public class Dijkstra {
  public static void main(String[] args) throws IOException {
    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

    int t = Integer.parseInt(bufferedReader.readLine().trim());

    IntStream.range(0, t).forEach(tItr -> {
      try {
        String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int n = Integer.parseInt(firstMultipleInput[0]);

        int m = Integer.parseInt(firstMultipleInput[1]);

        List<List<Integer>> edges = new ArrayList<>();

        IntStream.range(0, m).forEach(i -> {
          try {
            edges.add(
                    Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                            .map(Integer::parseInt)
                            .collect(toList())
            );
          } catch (IOException ex) {
            throw new RuntimeException(ex);
          }
        });

        int s = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> result = Result.shortestReach(n, edges, s);

        bufferedWriter.write(
                result.stream()
                        .map(Object::toString)
                        .collect(joining(" "))
                        + "\n"
        );
      } catch (IOException ex) {
        throw new RuntimeException(ex);
      }
    });

    bufferedReader.close();
    bufferedWriter.close();
  }
}
