import java.util.*;

public abstract class Player {
    protected String name;
    protected List<Domino> hand;

    public Player(String name) {
        this.name = name;
        this.hand = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addDomino(Domino d) {
        hand.add(d);
    }

    public int getHandPoints() {
        int sum = 0;
        for (Domino d : hand) {
            sum += d.totalPoints();
        }
        return sum;
    }

    public boolean hasPlayableDomino(int openLeft, int openRight) {
        for (Domino d : hand) {
            if (d.matches(openLeft) || d.matches(openRight)) {
                return true;
            }
        }
        return false;
    }

    public abstract Domino makeMove(int openLeft, int openRight, Scanner scanner);
    public boolean canMove(int openLeft, int openRight) {
        return hasPlayableDomino(openLeft, openRight);
    }

    public void removeDomino(Domino d) {
        hand.remove(d);
    }

    public void showHand() {
        System.out.println(name + " рука:");
        for (int i = 0; i < hand.size(); i++) {
            System.out.print(i + ":" + hand.get(i) + "  ");
        }
        System.out.println();
    }

    public List<Domino> getHand() {
        return hand;
    }
}