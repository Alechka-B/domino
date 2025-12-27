public class Domino {
    private int end1;
    private int end2;

    public Domino(int end1, int end2) {
        this.end1 = end1;
        this.end2 = end2;
    }

    public int getEnd1() {
        return end1;
    }

    public int getEnd2() {
        return end2;
    }

    public void flip() {
        int temp = end1;
        end1 = end2;
        end2 = temp;
    }

    public boolean matches(int number) {
        return end1 == number || end2 == number;
    }

    public int totalPoints() {
        return end1 + end2;
    }

    public String toString() {
        return "[" + end1 + "|" + end2 + "]";
    }
}