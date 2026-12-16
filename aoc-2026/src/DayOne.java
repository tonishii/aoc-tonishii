import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class DayOne extends Solver {
  public ArrayList<Integer> input = new ArrayList<>();

  public DayOne(File file) {
    try (Scanner scanner = new Scanner(file)) {
      while (scanner.hasNextInt()) {
        int line = scanner.nextInt();
        this.input.add(line);
      }

      // System.out.println(input);
    } catch (Exception e) {
      System.err.println("Error: " + e);
    }
  }

  @Override
  public Object solve() {
    HashMap<Integer, Integer> map = new HashMap<>();
    for (Integer id : this.input) {
      map.put(id, map.getOrDefault(id, 0) + 1);
    }

    map = map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
    .limit(3).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));

    Integer res = map.keySet().stream()
        .reduce(1, (a, b) -> a * b);
    return res;
  }

  @Override
  public Object solve2() {
    HashMap<Integer, Integer> map = new HashMap<>();
    for (Integer id : this.input) {
      map.put(id, map.getOrDefault(id, 0) + 1);
    }

    map = map.entrySet().stream().sorted(Map.Entry.comparingByValue())
    .limit(3).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));

    Integer res = map.keySet().stream()
        .reduce(1, (a, b) -> a * b);
    return res;
  }

}
