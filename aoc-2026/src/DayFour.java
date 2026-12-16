import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class DayFour extends Solver {
  public ArrayList<String> input = new ArrayList<>();

  public static final Character RED_CHARACTER = 'r';
  public static final Character ORANGE_CHARACTER = 'o';
  public static final Character YELLOW_CHARACTER = 'y';
  public static final Character GREEN_CHARACTER = 'g';
  public static final Character BLUE_CHARACTER = 'b';
  public static final Character VIOLET_CHARACTER = 'v';
  public static final Character UNDETERMINED_CHARACTER = '?';

  public DayFour(File file) {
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

  public static boolean hasSameChars(String str) {
    if (str == null || str.isEmpty()) {
      return false;
    }

    char first = str.charAt(0);
    for (int i = 1; i < str.length(); i++) {
      if (str.charAt(i) != first) {
        return false;
      }
    }
    return true;
  }

  public boolean buildPattern(String barcode, StringBuilder pattern, int n) {
    for (int i = 0; i < barcode.length(); i += n) {
      String currSeq = barcode.substring(i, Math.min(i + n, barcode.length()));

      if (pattern.isEmpty()) {
        pattern.append(currSeq);
        continue;
      }

      for (int j = 0; j < currSeq.length(); j++) {
        if (UNDETERMINED_CHARACTER == pattern.charAt(j) &&
            UNDETERMINED_CHARACTER != currSeq.charAt(j)) {
          pattern.setCharAt(j, currSeq.charAt(j));
        }

        if (UNDETERMINED_CHARACTER.equals(currSeq.charAt(j))) {
          continue;
        }

        if (pattern.charAt(j) != currSeq.charAt(j)) {
          // mismatch between pattern and sequence
          // System.out.println("Wrong pattern! Pattern: " + pattern);
          return false;
        }
      }
    }

    return true;
  }

  @Override
  public Object solve() {
    int nTotalInst = 0;

    for (String barcode : input) {

      // Min. will always be the no. of non repeating determined chars in the barcode
      for (int nInst = 1; nInst <= barcode.length(); nInst++) {
        StringBuilder pattern = new StringBuilder("");
        // Example: r??g??r
        // Pattern: r

        if (buildPattern(barcode, pattern, nInst)) {
          // System.out.println("Barcode: " + barcode + " Pattern: " + pattern + " Length: " + nInst);

          nTotalInst += nInst;
          break;
        }

        // System.out.println(pattern + " Pattern length: " + nInst);
      }
    }

    return nTotalInst;
  }

  @Override
  public Object solve2() {
    int nInst = 0;
    return nInst;
  }
}