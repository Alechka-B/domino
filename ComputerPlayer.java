import java.util.*;

public class ComputerPlayer extends Player {
    public ComputerPlayer(String name) {
        super(name);
    }

    @Override
    public Domino makeMove(int openLeft, int openRight, Scanner scanner) {
        // выбирает первую подходящую карту
        for (int i = 0; i < hand.size(); i++) {
            Domino d = hand.get(i);
            if (d.matches(openLeft) || d.matches(openRight)) {
                // поворот если нужен
                if (d.matches(openLeft) && d.getEnd2() != openLeft) {
                    d.flip();
                } else if (d.matches(openRight) && d.getEnd1() != openRight) {
                    d.flip();
                }
                hand.remove(i);
                System.out.println("Компьютер играет: " + d);
                return d;
            }
        }
        System.out.println("Компьютер пропускает.");
        return null; // Если ничего подходящего
    }
}