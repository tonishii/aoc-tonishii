import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;

public class DayFive extends Solver {
  public String input;

  public DayFive(File file) {
    try (Scanner scanner = new Scanner(file)) {
      while (scanner.hasNext()) {
        this.input = scanner.nextLine();
      }

      // System.out.println(input);
    } catch (Exception e) {
      System.err.println("Error: " + e);
    }
  }

  private String parseInstruction(String inst, String value) {
    // Instructions:
    // [A]
    // [*A]
    // [/A]
    // [A->B]
    // [oct]
    // [bksp]

    String res = "";
    inst = inst.substring(1, inst.length() - 1);
    // System.out.println(inst);

    if (inst.matches("\\d+")) {
      if (value == "0") {
        res = inst;
      } else {
        res = value + inst;
      }
    } else if (inst.matches("\\*\\d+")) {
      res = String.valueOf(Integer.parseInt(inst.substring(1)) * Integer.parseInt(value));
    } else if (inst.matches("/\\d+")) {
      res = String.valueOf(Math.floorDiv(Integer.parseInt(value), Integer.parseInt(inst.substring(1))));
    } else if (inst.matches("\\d+->\\d+")) {
      String[] parts = inst.split("->");
      res = value.replace(parts[0], parts[1]);
    } else if (inst.equals("oct")) {
      res = Integer.toOctalString(Integer.parseInt(value));
    } else if (inst.equals("bksp")) {
      if (value.length() > 1) {
        res = value.substring(0, value.length() - 1);
      } else {
        res = "0";
      }
    }

    // System.out.println("Instruction: " + inst + " I. Value: " + value + " Result: " + res);
    return res;
  }

  public record Node(String text, int depth) {}
  public void bfsInst(Queue<Node> queue, Set<String> visited, ArrayList<String> instList, int maxDepth) {
    if (queue.isEmpty()) {
      return;
    }

    Node currNode = queue.poll();

    if (currNode.depth < maxDepth)
    for (String inst : instList) {
      String newVal = parseInstruction(inst, currNode.text);

      // System.out.println("Depth: " + currNode.depth + " Instruction: " + inst + " I. Value: " + currNode.text + " Result: " + newVal);
      if (!visited.contains(newVal)) {
        visited.add(newVal);
        queue.add(new Node(newVal, currNode.depth + 1));
      }
    }

    bfsInst(queue, visited, instList, maxDepth);
  }

  public void dfsInst(Queue<String> queue, Set<String> visited, ArrayList<String> instList) {
    if (queue.isEmpty()) {
      return;
    }

    String currNode = queue.poll();

    for (String inst : instList) {
      String newVal = parseInstruction(inst, currNode);

      // System.out.println("Instruction: " + inst + "I. Value: " + currNode + " Result: " + newVal);

      if (newVal.length() > 4) {
        continue;
      }

      if (!visited.contains(newVal)) {
        visited.add(newVal);
        queue.add(newVal);

        dfsInst(queue, visited, instList);
      }
    }
  }

  @Override
  public Object solve() {
    ArrayList<String> instList = new ArrayList<>();
    instList.addAll(Arrays.asList(input.split(" ")));

    Queue<Node> queue = new ArrayDeque<>();
    HashSet<String> visited = new HashSet<>();

    queue.add(new Node("0", 0));
    visited.add("0");

    // TC: O(n^d * n), where n is the no. of instructions and d is the target depth.
    bfsInst(queue, visited, instList, 3);

    int sum = 0;
    for (String num : visited) {
      sum += Integer.parseInt(num);
    }

    return sum;
  }

  @Override
  public Object solve2() {
    ArrayList<String> instList = new ArrayList<>();
    instList.addAll(Arrays.asList(input.split(" ")));

    Queue<String> queue = new ArrayDeque<>();
    HashSet<String> visited = new HashSet<>();

    queue.add("0");
    visited.add("0");

    // TC: O(n^d * n), where n is the no. of instructions and d is the max depth.
    dfsInst(queue, visited, instList);

    int sum = 0;
    for (String num : visited) {
      sum += Integer.parseInt(num);
    }

    return sum;
  }
}
