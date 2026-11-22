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

class Result1 {

  /*
   * Complete the 'missingNumbers' function below.
   *
   * The function is expected to return an INTEGER_ARRAY.
   * The function accepts following parameters:
   *  1. INTEGER_ARRAY arr
   *  2. INTEGER_ARRAY brr
   */

  public static List<Integer> missingNumbers(List<Integer> arr, List<Integer> brr) {
    List<Integer> missingNumbers = new ArrayList<>();
    HashMap<Integer, Integer> hm = new HashMap<>();
    for (int i: brr){
      System.out.println(i);
      hm.put(i, hm.getOrDefault(i, 0) + 1);
    }
    for (int j: arr){
      hm.put(j, hm.get(j) - 1);
    }
    for (int num: hm.keySet()){
      if (hm.get(num) > 0){
        System.out.println(num);
        missingNumbers.add(num);
      }
    }
    return missingNumbers;
  }
}

public class MissingNumber1 {
  public static void main(String[] args) throws IOException {
    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

    int n = Integer.parseInt(bufferedReader.readLine().trim());

    List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Integer::parseInt)
            .collect(toList());

    int m = Integer.parseInt(bufferedReader.readLine().trim());

    List<Integer> brr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
            .map(Integer::parseInt)
            .collect(toList());

    List<Integer> result = Result1.missingNumbers(arr, brr);

    bufferedWriter.write(
            result.stream()
                    .map(Object::toString)
                    .collect(joining(" "))
                    + "\n"
    );

    bufferedReader.close();
    bufferedWriter.close();
  }
}
