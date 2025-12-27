import java.util.*;

public class Game {
    private static final Scanner scanner = new Scanner(System.in);
    private DominoSet set;
    private Player human;
    private Player computer;
    private Deque<Domino> table = new LinkedList<>();
    private int openLeft, openRight;

    public void start() {
        set = new DominoSet();
        human = new HumanPlayer("ваша");
        computer = new ComputerPlayer("компьютер");

        // раздаем по 7
        for (int i = 0; i < 7; i++) {
            human.addDomino(set.draw());
            computer.addDomino(set.draw());
        }

        Domino starter = null;
        if (!human.getHand().isEmpty()) {
            starter = human.getHand().remove(0);
        } else if (!computer.getHand().isEmpty()) {
            starter = computer.getHand().remove(0);
        }
        table.add(starter);
        openLeft = starter.getEnd1();
        openRight = starter.getEnd2();

        System.out.println("Стартовая карта: " + starter);
        printTable();

        boolean humanTurn = true;
        boolean gameOver = false;

        while (!gameOver) {
            if (humanTurn) {
                System.out.println("\nВаш ход.");
                if (human.canMove(openLeft, openRight)) {
                    Domino d = human.makeMove(openLeft, openRight, scanner);
                    if (d != null) {
                        if (d.matches(openLeft)) {
                            if (d.getEnd2() != openLeft) {
                                d.flip();
                            }
                            table.addFirst(d);
                            openLeft = d.getEnd1();
                        } else {
                            if (d.getEnd1() != openRight) {
                                d.flip();
                            }
                            table.addLast(d);
                            openRight = d.getEnd2();
                        }
                    } else {
                        System.out.println("Вы пропускаете ход.");
                    }
                } else {
                    System.out.println("Нет подходящих карт, пропускаете ход.");
                }

                if (human.getHand().isEmpty()) {
                    System.out.println("Поздравляю! Вы выиграли!");
                    gameOver = true;
                }
                humanTurn = false;
            } else {
                System.out.println("\nХод компьютера.");
                if (computer.canMove(openLeft, openRight)) {
                    Domino d = computer.makeMove(openLeft, openRight, scanner);
                    if (d != null) {
                        if (d.matches(openLeft)) {
                            if (d.getEnd2() != openLeft) d.flip();
                            table.addFirst(d);
                            openLeft = d.getEnd1();
                        } else {
                            if (d.getEnd1() != openRight) d.flip();
                            table.addLast(d);
                            openRight = d.getEnd2();
                        }
                    } else {
                        System.out.println("Компьютер пропускает ход.");
                    }
                } else {
                    System.out.println("Компьютер пропускает ход.");
                }

                if (computer.getHand().isEmpty()) {
                    System.out.println("Компьютер выиграл!");
                    gameOver = true;
                }
                humanTurn = true;
            }

            if (!human.canMove(openLeft, openRight) && !computer.canMove(openLeft, openRight)) {
                System.out.println("Нет доступных ходов для обоих. Игра окончена.");
                printFinalScores();
                gameOver = true;
            }
        }

        System.out.println("Игра завершена.");
    }

    private void printTable() {
        System.out.print("Текущий стол: ");
        for (Domino d : table) {
            System.out.print(d + " ");
        }
        System.out.println();
    }

    private void printFinalScores() {
        int humanPoints = human.getHandPoints();
        int computerPoints = computer.getHandPoints();
        System.out.println("Очки: ");
        System.out.println("Вы: " + humanPoints);
        System.out.println("Компьютер: " + computerPoints);
        if (humanPoints < computerPoints) {
            System.out.println("Вы выиграли по очкам!");
        } else if (humanPoints > computerPoints) {
            System.out.println("Проиграли по очкам.");
        } else {
            System.out.println("Ничья.");
        }
    }

    public static void main(String[] args) {
        new Game().start();
    }
}