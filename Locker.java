public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException(
                    "Error: invalid locker number"
            );
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Error: a locker size must be 1-100"
            );
        }

        this.number = number;
        this.size = size;
        owner = null;
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    public boolean isFree() {
        return owner == null;
    }

    public void put(Student student) {
        if (!isFree() || student == null
                || student.getBagSize() > size) {
            throw new IllegalArgumentException(
                    "Error: cannot use this locker"
            );
        }

        owner = student;
    }

    public void take() {
        if (isFree()) {
            throw new IllegalArgumentException(
                    "Error: locker is already free"
            );
        }

        owner = null;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }

        return size - owner.getBagSize();
    }
}