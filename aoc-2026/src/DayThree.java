import java.io.File;
import java.util.Scanner;

public class DayThree extends Solver {
  public Character[][] input;
  public int n = -1;

  public static final Character TREE_CHARACTER = '#';
  public static final Character GROUND_CHARACTER = '.';

  public DayThree(File file) {
    try (Scanner scanner = new Scanner(file)) {
      int i = 0;
      while (scanner.hasNext()) {
        String line = scanner.nextLine();

        if (n == -1) {
          n = line.length();
          this.input = new Character[n][n];
        }

        int j = 0;
        for (Character c : line.toCharArray()) {
          this.input[i][j] = c;
          j++;
        }
        i++;
      }

      // for (Character[] line : input) {
      //   for (Character c : line) {
      //     System.out.print(c + " ");
      //   }
      //   System.out.println();
      // }
    } catch (Exception e) {
      System.err.println("Error: " + e);
    }
  }

  public record Coordinate(int x, int y) {}

  public boolean searchDirection(Coordinate startPos, Coordinate currPos, Coordinate dirVector) {
    boolean res = false;

    for (int i = currPos.x ; i < n ; i += dirVector.x) {
      for (int j = currPos.y ; j < n ; j += dirVector.y) {

      }
    }
    return res;
  }

  @Override
  public Object solve2() {
    int nSquares = 0;

    for (int i = 0; i < n; i++) {
      for (int j = 0; j < n; j++) {
        Character c = this.input[i][j];

        if (c.equals(TREE_CHARACTER)) {
          int nLength = 0, nMisal = 0;

          // Search for length and misalignment
          while (true) {
            nLength++;

            if (j + nLength >= n || i + nLength + nMisal >= n) {
              nLength = 1;
              nMisal++;
            }

            if (j - nMisal < 0 || j + nLength >= n || i + nLength + nMisal >= n) {
              break;
            }

            // System.out.println(nLength + " " + nMisal);
            if (this.input[i + nMisal][j + nLength].equals(TREE_CHARACTER) &&
                this.input[i + nLength + nMisal][j + nLength - nMisal].equals(TREE_CHARACTER) &&
                this.input[i + nLength][j - nMisal].equals(TREE_CHARACTER)) {
              // System.out.println(i + "," + j + " - " + (i + nMisal) + "," + (j + nLength) + " - " + (i + nLength + nMisal) + "," + (j + nLength - nMisal) + " - " + (i + nLength) + "," + (j - nMisal));
              nSquares++;
            }
          }

          // Extremes: i + nM + nL
          // j + nL, j - nM

          // i + nM, j + nL
          // i + nM + nL, j + nL - nM
          // i + nL, j - nM
        } else continue;
      }
    }

    return nSquares;
  }

  @Override
  public Object solve() {
    int nSquares = 0;

    for (int i = 0; i < n; i ++) {
      for (int j = 0; j < n; j++) {
        Character c = this.input[i][j];

        if (c.equals(TREE_CHARACTER)) {
          int nLength = 1;

          while (true) {
            if (nLength + i >= n || nLength + j >= n) { break; }

            if (
              this.input[i + nLength][j].equals(TREE_CHARACTER) &&
              this.input[i + nLength][j + nLength].equals(TREE_CHARACTER) &&
              this.input[i][j + nLength].equals(TREE_CHARACTER)) {
              // System.out.println(i + "," + j + " - " + (i + nLength) + "," + j + " - " + (i + nLength) + "," + (j + nLength) + " - " + i + "," + (j + nLength));
              nSquares++;
            }

            nLength++;
          }
        } else continue;
      }
    }

    return nSquares;
  }
}