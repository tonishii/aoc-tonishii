import java.io.File;
import java.util.Scanner;

public class Driver {
  public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) {
      System.out.print("Enter day: ");
      int nDay = scanner.nextInt();

      File file = new File("input/day" + nDay + ".txt");

      Solver solver = switch (nDay) {
        case 1 -> new DayOne(file);
        case 2 -> new DayTwo(file);
        case 3 -> new DayThree(file);
        case 4 -> new DayFour(file);
        case 5 -> new DayFive(file);
        // case 2 -> new DayTwo(file);
        // case 2 -> new DayTwo(file);
        // case 2 -> new DayTwo(file);
        default -> throw new IllegalArgumentException("Error: Wrong day bro.");
      };

      System.out.print("Press Enter if part 2: ");
      String line = scanner.nextLine();
      line = scanner.nextLine();

      if (line.isEmpty()) {
        System.out.println("Result: " + solver.solve2());
      } else {
        System.out.println("Result: " + solver.solve());
      }
    } catch (Exception e) {
      System.err.println("Error: " + e);
      e.printStackTrace();
    }
  }
}
