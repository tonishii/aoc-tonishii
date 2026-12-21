import java.io.File;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DaySeven extends Solver {
  public ArrayList<String> input = new ArrayList<>();

  private static final Pattern AtLocInstPtn = Pattern.compile("(\\w+) is at ([+-]?\\d+),([+-]?\\d+)");
  private static final Pattern FromLocInstPtn = Pattern.compile("(\\w+) is ([+-]?\\d+),([+-]?\\d+) from (\\w+)");
  private static final Pattern BtwnLocInstPtn = Pattern.compile("(\\w+) is between (\\w+) and (\\w+)");


  private static final String target = "SHOVEL";

  public DaySeven(File file) {
    try (Scanner scanner = new Scanner(file)) {
      while (scanner.hasNextLine()) {
        String line = scanner.nextLine();
        this.input.add(line);
      }

    //      for (String string : input) {
    //        System.out.println(string);
    //      }
    } catch (Exception e) {
      System.err.println("Error: " + e);
    }
  }

  public class Node {
    public String key;
    public DaySix.Coordinate dvalue = null;
    public DaySix.Coordinate value = null;
    public LocInst inst;

    public enum LocInst {
      AT,
      FROM,
      BETWEEN,
    }

    public List<Node> parents = new ArrayList<>();

    public Node(String key) {
      this.key = key;
    }

    public Node(String key, LocInst inst, DaySix.Coordinate value) {
      this.key = key;
      this.value = value;
      this.inst = inst;
    }
  }

  @Override
  public Object solve() {
    Map<String, Node> nodes = new HashMap<>();
    ArrayDeque<String> queue = new ArrayDeque<>(this.input);
    Map<String, DaySix.Coordinate> locMap = new HashMap<>();

    // Initialize the graph
    while (!queue.isEmpty()){
      String line = queue.poll();
      Matcher m;

      if ((m = AtLocInstPtn.matcher(line)).matches()) {
        String key = m.group(1);
        DaySix.Coordinate value = new DaySix.Coordinate(Integer.parseInt(m.group(2)), Integer.parseInt(m.group(3)));

        nodes.put(key, new Node(key, Node.LocInst.AT, value));
      } else if ((m = FromLocInstPtn.matcher(line)).matches()) {
        String key = m.group(1);

        int dx = Integer.parseInt(m.group(2));
        int dy = Integer.parseInt(m.group(3));

        String from = m.group(4);
        Node fromNode = nodes.get(from);

        if (fromNode != null) {
          DaySix.Coordinate cFrom = locMap.get(from);
          DaySix.Coordinate value = new DaySix.Coordinate(cFrom.x() + dx, cFrom.y() + dy);

          Node keyNode = nodes.compute(key, (_,_) -> new Node(key, Node.LocInst.FROM,value));
          keyNode.parents.add(fromNode);
        } else {
          fromNode = nodes.computeIfAbsent(from, _ -> new Node(from));
          Node keyNode = nodes.compute(key, (_,_) -> new Node(key));

          keyNode.dvalue = new DaySix.Coordinate(dx, dy);
          keyNode.inst = Node.LocInst.FROM;
          keyNode.parents.add(fromNode);
        }
      } else if ((m = BtwnLocInstPtn.matcher(line)).matches()) {
        String key = m.group(1);

        String source = m.group(2);
        String dest = m.group(3);


        DaySix.Coordinate cSource = locMap.get(source);

        DaySix.Coordinate cDest = locMap.get(dest);

        if (cSource == null || cDest == null) {
          queue.add(line);
          continue;
        }

        value = new DaySix.Coordinate((cSource.x() + cDest.x())/2, (cSource.y() + cDest.y())/2);
      }
    }

    return locMap.get(target);
  }

  @Override
  public Object solve2() {
    return 0;
  }
}