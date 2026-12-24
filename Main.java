import java.util.Scanner;

public class Main {

    private static LockerRoom newRoom() {
        int[] sizes = {10, 20, 20, 30, 50, 80};

        LockerRoom room = new LockerRoom(sizes.length);

        for (int i = 0; i < sizes.length; i++) {
            room.addLocker(sizes[i]);
        }

        return room;
    }

    private static void day(String barcode) {
        if (barcode.length() != 6) {
            System.out.println("Error: enter six digits");
            return;
        }

        int[] bags = new int[6];

        for (int i = 0; i < 6; i++) {
            char digit = barcode.charAt(i);

            if (digit < '0' || digit > '9') {
                System.out.println("Error: enter six digits");
                return;
            }

            bags[i] = (digit - '0' + 1) * 5;
        }

        LockerRoom room = newRoom();

        for (int i = 0; i < 6; i++) {
            Student student = new Student(
                    "S" + (i + 1), bags[i]
            );

            System.out.println(room.put(student));
        }

        System.out.println(room.take("S2"));
        System.out.println(room.take("S5"));

        System.out.println(
                room.put(new Student("S7", 40))
        );

        System.out.println(
                room.put(new Student("S8", 15))
        );

        System.out.print(room.report(true));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        LockerRoom room = newRoom();

        System.out.print(room.report(false));

        System.out.println(
                "Commands: put NAME SIZE, take NAME, where NAME, status, report"
        );

        System.out.println(
                "day BARCODE (separate run), reset, empty, add SIZE, exit"
        );

        while (scanner.hasNextLine()) {
            String[] words = scanner.nextLine()
                    .trim().split("\\s+");

            String command = words[0];

            try {
                if (command.equals("exit")
                        && words.length == 1) {
                    break;

                } else if (command.equals("put")
                        && words.length == 3) {

                    int size = Integer.parseInt(words[2]);

                    Student student = new Student(
                            words[1], size
                    );

                    System.out.println(room.put(student));

                } else if (command.equals("take")
                        && words.length == 2) {

                    System.out.println(room.take(words[1]));

                } else if (command.equals("where")
                        && words.length == 2) {

                    System.out.println(room.where(words[1]));

                } else if (command.equals("status")
                        && words.length == 1) {

                    System.out.print(room.report(false));

                } else if (command.equals("report")
                        && words.length == 1) {

                    System.out.print(room.report(true));

                } else if (command.equals("day")
                        && words.length == 2) {

                    day(words[1]);

                } else if (command.equals("reset")
                        && words.length == 1) {

                    room = newRoom();

                    System.out.print(room.report(false));

                } else if (command.equals("empty")
                        && words.length == 1) {

                    room = new LockerRoom(6);

                    System.out.println(
                            "Room cleared. Use add SIZE or reset."
                    );

                } else if (command.equals("add")
                        && words.length == 2) {

                    room.addLocker(
                            Integer.parseInt(words[1])
                    );

                    System.out.println("Locker added");

                } else {
                    System.out.println(
                            "Error: check the command"
                    );
                }

            } catch (NumberFormatException e) {
                System.out.println(
                        "Error: enter a whole number"
                );

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}