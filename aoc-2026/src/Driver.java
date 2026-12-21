void main() {
    try (Scanner scanner = new Scanner(System.in)) {
        IO.print("Enter day: ");
        int nDay = scanner.nextInt();

        Solver solver = getSolver(nDay);

        IO.print("Press Enter if part 2: ");
        String line = scanner.nextLine();
        line = scanner.nextLine();

        if (line.isEmpty()) {
            IO.println("Result: " + solver.solve2());
        } else {
            IO.println("Result: " + solver.solve());
        }
    } catch (Exception e) {
        System.err.println("Error: " + e);
        e.printStackTrace();
    }
}

private static Solver getSolver(int nDay) {
    File file = new File("input/day" + nDay + ".txt");

    return switch (nDay) {
        case 1 -> new DayOne(file);
        case 2 -> new DayTwo(file);
        case 3 -> new DayThree(file);
        case 4 -> new DayFour(file);
        case 5 -> new DayFive(file);
        case 6 -> new DaySix(file);
        case 7 -> new DaySeven(file);
        default -> throw new IllegalArgumentException("Error: Wrong day bro.");
    };
}
