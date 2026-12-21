import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;


public class DaySix extends Solver {
  public ArrayList<String> input = new ArrayList<>();

  public static final Coordinate l1 = new Coordinate(47, 30);
  public static final Coordinate l2 = new Coordinate(29, 59);
  public static final Coordinate l3 = new Coordinate(56, 35);

  // public static final Coordinate l1 = new Coordinate(11, 20);
  // public static final Coordinate l2 = new Coordinate(10, 22);
  // public static final Coordinate l3 = new Coordinate(12, 20);

  public DaySix(File file) {
    try (Scanner scanner = new Scanner(file)) {
      while (scanner.hasNextLine()) {
        String line = scanner.nextLine();
        this.input.add(line);
      }

      // for (String string : input) {
      //   System.out.println(string);
      // }
    } catch (Exception e) {
      System.err.println("Error: " + e);
    }
  }

  @Override
  public Object solve() {
    HashMap<String, ArrayList<String>> adjList = new HashMap<>();
    Queue<String> queue = new ArrayDeque<>();
    HashSet<String> visited = new HashSet<>();

    // Build graph
    buildGraph(adjList);
    // System.out.println(adjList);

    // At most a vertex can have 4 connections.
    // A corner is a vertex with only two adj. connections.
    // An edge is a vertex with three adj. conns.

    for (String key : adjList.keySet()) {
      if (adjList.get(key).size() == 2) {
        queue.add(key);
        visited.add(key);
      }
    }

    while (adjList.size() > 1 && !queue.isEmpty()) {
      String nextVt = queue.poll(); // Key
      ArrayList<String> adjVts = adjList.remove(nextVt); // Edges

      if (adjVts == null) continue;

      for (String adjVt : adjVts) {
        ArrayList<String> neighbors = adjList.get(adjVt);
        if (neighbors != null) {
          neighbors.remove(nextVt);
          if (neighbors.size() == 2 && visited.add(adjVt)) {
            queue.add(adjVt);
          }
        }
      }
    }

    // Middle
    return adjList.keySet().iterator().next();
  }

  private void buildGraph(HashMap<String, ArrayList<String>> adjList) {
    for (String line : this.input) {
      String vertex = line.split("-")[0];
      ArrayList<String> adjVts = new ArrayList<>(Arrays.asList(line.split("-")[1].split(",")));

      adjList.computeIfAbsent(vertex, _-> new ArrayList<>()).addAll(adjVts);

      for (String adjVt : adjVts) {
        adjList.computeIfAbsent(adjVt, _ -> new ArrayList<>()).add(vertex);
      }
    }
  }

  private Map<String, Integer> bfsDistFromSource(Map<String, ArrayList<String>> adjList, String source) {
    Map<String, Integer> dist = new HashMap<>();
    Queue<String> queue = new ArrayDeque<>();
    dist.put(source, 0);
    queue.add(source);

    while (!queue.isEmpty()) {
      String nextVt = queue.poll(); // Key
      int d = dist.get(nextVt);

      for (String adjVt : adjList.get(nextVt)) {
        if (!dist.containsKey(adjVt)) {
          dist.put(adjVt, d + 1);
          queue.add(adjVt);
        }
      }
    }

    return dist;
  }

  public static record Coordinate(int x, int y) {}

  private Coordinate transform(Coordinate c, int mode) {
    return switch(mode) {
      case 0 -> new Coordinate(c.x, c.y);
      case 1 -> new Coordinate(-c.x, c.y);
      case 2 -> new Coordinate(c.x, -c.y);
      case 3 -> new Coordinate(-c.x, -c.y);
      case 4 -> new Coordinate(c.y, c.x);
      case 5 -> new Coordinate(-c.y, c.x);
      case 6 -> new Coordinate(c.y, -c.x);
      case 7 -> new Coordinate(-c.y, -c.x);
      default -> throw new IllegalArgumentException("Wrong mode.");
    };
  }

  @Override
  public Object solve2() {
    HashMap<String, ArrayList<String>> adjList = new HashMap<>();

    // Build graph
    buildGraph(adjList);
    // System.out.println(adjList);

    ArrayList<String> corners = new ArrayList<>();

    for (String key : adjList.keySet()) {
      if (adjList.get(key).size() == 2) corners.add(key);
    }

    String cornerOne = corners.getFirst();
    Map<String, Integer> distOne = bfsDistFromSource(adjList, cornerOne);

    String cornerTwo = corners.stream()
      .filter(c -> !c.equals(cornerOne))
      .min(Comparator.comparingInt(distOne::get))
      .orElseThrow();

    Map<String, Integer> distTwo = bfsDistFromSource(adjList, cornerTwo);

    // System.out.println("distOne: " + distOne);
    // System.out.println("distTwo: " + distTwo);

    // Assign a temporary coord grid for each node using the coords based off c1 and c2.
    Map<String, Coordinate> tempCoords = new HashMap<>();
    for (String node : adjList.keySet()) {
      int x = (distOne.get(node) + distTwo.get(node) - distOne.get(cornerTwo)) / 2;
      int y = (distOne.get(node) - distTwo.get(node) + distOne.get(cornerTwo)) / 2;
      tempCoords.put(node, new Coordinate(x, y));
    }

    // Adjust orientation until the given coords match.
    for (int i = 0; i < 8; i++) {
      Coordinate c1 = transform(tempCoords.get("1"), i);
      int x = l1.x - c1.x;
      int y = l1.y - c1.y;

      // System.out.println("Light ID 1: " + x + ", " + y);
      Coordinate c2 = transform(tempCoords.get("2"), i);
      Coordinate c3 = transform(tempCoords.get("3"), i);

      if (c2.x + x == l2.x && c2.y + y == l2.y &&
          c3.x + x == l3.x && c3.y + y == l3.y) {
        Coordinate c2026 = transform(tempCoords.get("2026"), i);
        return (c2026.x + x) + "," + (c2026.y + y);
      }
    }

    return "No valid configuration";
  }
}