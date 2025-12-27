import java.util.*;

public class DominoSet {
    private List<Domino> pieces;

    public DominoSet() {
        pieces = new ArrayList<>();
        for (int i = 0; i <= 6; i++) {
            for (int j = i; j <= 6; j++) {
                pieces.add(new Domino(i, j));
            }
        }
        Collections.shuffle(pieces);
    }

    public boolean isEmpty() {
        return pieces.isEmpty();
    }

    public Domino draw() {
        if (pieces.isEmpty()) return null;
        return pieces.remove(pieces.size() - 1);
    }
}