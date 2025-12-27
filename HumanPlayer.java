import java.util.*;

public class HumanPlayer extends Player {
    public HumanPlayer(String name) {
        super(name);
    }

    @Override
    public Domino makeMove(int openLeft, int openRight, Scanner scanner) {
        showHand();
        System.out.println("Открытые концы: " + openLeft + " и " + openRight);
        if (!hasPlayableDomino(openLeft, openRight)) {
            System.out.println("Нет подходящих карт, пропускаете ход.");
            return null;
        }
        while (true) {
            System.out.println("Введите индекс карты для хода или -1 для пропуска:");
            int index = scanner.nextInt();
            if (index == -1) {
                return null;
            }
            if (index >= 0 && index < hand.size()) {
                Domino chosen = hand.get(index);
                if (chosen.matches(openLeft) || chosen.matches(openRight)) {
                    // повернуть, если надо
                    if (chosen.matches(openLeft) && chosen.getEnd2() != openLeft) {
                        chosen.flip();
                    } else if (chosen.matches(openRight) && chosen.getEnd1() != openRight) {
                        chosen.flip();
                    }
                    hand.remove(index);
                    return chosen;
                } else {
                    System.out.println("Эта карта не подходит. Попробуйте другую.");
                }
            } else {
                System.out.println("Неверный индекс. Попробуйте снова.");
            }
        }
    }
}