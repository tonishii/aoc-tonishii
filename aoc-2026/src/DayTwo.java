import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class DayTwo extends Solver {
  public String input;

  public DayTwo(File file) {
    try (Scanner scanner = new Scanner(file)) {
      while (scanner.hasNext()) {
        this.input = scanner.nextLine();
      }

      // System.out.println(input);
    } catch (Exception e) {
      System.err.println("Error: " + e);
    }
  }

  public static int findNextInRepSeq(String repSeq, int currIdx, Character target) {
    int idx = currIdx;

    int distance = 1;
    while (true) {
      Character curr = repSeq.charAt(idx % repSeq.length());

      // System.out.println(curr + " " + idx + " distance: " + distance + " target: " + target);
      if (curr.equals(target)) {
        return distance % repSeq.length();
      }

      distance++;
      idx++;
    }
  }

  @Override
  public Object solve2() {
    String waypointSeq = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv";
    HashMap<Character, Integer> programCount = new HashMap<>();

    for (char program : this.input.toCharArray()) {
      programCount.put(program, programCount.getOrDefault(program, 0) + 1);
    }

    int distance = 1;
    while (!programCount.isEmpty()) {
      Character maxColor = null;
      int maxDistance = Integer.MIN_VALUE;

      for (Character color : programCount.keySet()) {
        int currentDist = findNextInRepSeq(waypointSeq, distance, color);
        // System.out.println(color + " " + currentDist);
        if (currentDist > maxDistance) {
          maxDistance = currentDist;
          maxColor = color;
        }
      }

      // System.out.println(maxColor + ": " + maxDistance + " " + programCount + " " + distance);
      programCount.compute(maxColor, (key, val) -> (val > 1) ? val - 1 : null);
      distance += maxDistance;
    }

    return distance - 1;
  }


  @Override
  public Object solve() {
    String waypointSeq = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv";
    ArrayList<String> programSeq = new
    ArrayList<>(Arrays.asList(this.input.split("")));
    int distance = 1;

    while (programSeq.size() > 0) {
      String currWaypoint = String.valueOf(waypointSeq.charAt(distance %
      waypointSeq.length()));
      // System.out.println(currWaypoint + " " + distance + " " + programSeq);

      if (currWaypoint.equals(programSeq.getFirst())) {
        programSeq.removeFirst();
      }

      distance++;
    }
    return distance - 1;
  }
}
