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

  @Override
  public Object solve() {
    ArrayDeque<String> queue = new ArrayDeque<>(this.input);
    Map<String, DaySix.Coordinate> locMap = new HashMap<>();

    while (!queue.isEmpty()){
      String line = queue.poll();

      Matcher m;
      String key = null;
      DaySix.Coordinate value = null;

      if ((m = AtLocInstPtn.matcher(line)).matches()) {
        key = m.group(1);
        value = new DaySix.Coordinate(Integer.parseInt(m.group(2)), Integer.parseInt(m.group(3)));

      } else if ((m = FromLocInstPtn.matcher(line)).matches()) {
        key = m.group(1);

        int dx = Integer.parseInt(m.group(2));
        int dy = Integer.parseInt(m.group(3));

        String from = m.group(4);
        DaySix.Coordinate cFrom = locMap.get(from);

        if (cFrom == null) {
          queue.add(line);
          continue;
        }

        value = new DaySix.Coordinate(cFrom.x() + dx, cFrom.y() + dy);
      } else if ((m = BtwnLocInstPtn.matcher(line)).matches()) {
        key = m.group(1);

        String source = m.group(2);
        DaySix.Coordinate cSource = locMap.get(source);

        String dest = m.group(3);
        DaySix.Coordinate cDest = locMap.get(dest);

        if (cSource == null || cDest == null) {
          queue.add(line);
          continue;
        }

        value = new DaySix.Coordinate((cSource.x() + cDest.x())/2, (cSource.y() + cDest.y())/2);
      }

      if (key != null) {
        locMap.put(key, value);
      }

      if (locMap.containsKey(target)) {
        return locMap.get(target);
      }
    }

    return locMap.get(target);
  }

  @Override
  public Object solve2() {
    return 0;
  }
}