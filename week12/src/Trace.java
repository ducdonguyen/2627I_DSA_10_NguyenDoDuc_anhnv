import java.util.HashMap;

public class Trace {
  public static void helper(int x, int[] arr){
    HashMap<Integer, Integer> hm = new HashMap<>();
    for (int i = 2; i <= arr.length + 1; i++){
      hm.put(arr[i - 2], i);
    }
    for (int i = 0; i < arr.length; i++){
      int next = hm.get(x);
      System.out.println(Integer.toString(x) + "->" + Integer.toString(next));
      x = next;
    }
  }
  public static void main(String[] args){
    int x = 1;
    int[] input = {3, 1, 2, 4, 5};
    helper(x, input);
  }
}
