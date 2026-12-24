public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException(
                    "Error: invalid capacity"
            );
        }

        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalArgumentException(
                    "Error: room is full"
            );
        }

        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    private Locker find(String name) {
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];

            if (!locker.isFree()
                    && locker.getOwner().getName().equals(name)) {
                return locker;
            }
        }

        return null;
    }

    public String put(Student student) {
        if (student == null) {
            return "Error: missing student";
        }

        String name = student.getName();

        if (find(name) != null) {
            return "Error: " + name + " already has a locker";
        }

        Locker best = null;

        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];

            if (current.isFree()
                    && current.getSize() >= student.getBagSize()) {

                if (best == null
                        || current.getSize() < best.getSize()) {
                    best = current;
                }
            }
        }

        if (best == null) {
            return "Error: no free locker for " + name;
        }

        best.put(student);

        return name + " -> locker " + best.getNumber()
                + " (" + best.getSize() + " l)";
    }

    public String take(String name) {
        Locker locker = find(name);

        if (locker == null) {
            return "Error: " + name + " has no locker";
        }

        locker.take();

        return name + " took the bag from locker "
                + locker.getNumber();
    }

    public String where(String name) {
        Locker locker = find(name);

        if (locker == null) {
            return "Error: " + name + " has no locker";
        }

        return name + ": locker " + locker.getNumber();
    }

    public String report(boolean details) {
        String result = "";

        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bags = 0;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];

            result += "Locker " + locker.getNumber()
                    + " (" + locker.getSize() + " l): ";

            if (locker.isFree()) {
                result += "free";
                freeVolume += locker.getSize();
            } else {
                Student owner = locker.getOwner();

                result += owner.getName()
                        + ", bag " + owner.getBagSize() + " l";

                occupied++;

                occupiedVolume += locker.getSize();

                bags += owner.getBagSize();

                if (details) {
                    result += ", empty "
                            + locker.getEmptySpace() + " l";
                }
            }

            result += "\n";
        }

        if (details) {
            result += "Occupied lockers: "
                    + occupied + " of " + count + "\n";

            result += "Free volume: "
                    + freeVolume + " l\n";

            result += "Occupied volume: "
                    + occupiedVolume + " l (bags "
                    + bags + " l, empty "
                    + (occupiedVolume - bags) + " l)\n";
        }

        return result;
    }
}