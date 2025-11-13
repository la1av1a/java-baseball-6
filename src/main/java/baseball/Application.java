package baseball;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("숫자 야구 게임을 시작합니다.");

        boolean playing = true;
        while (playing) {
            List<Integer> computer = generateComputerNumbers();
            playGame(computer);
            playing = askRestart();
        }
    }

    private static List<Integer> generateComputerNumbers() {
        List<Integer> computer = new ArrayList<>();
        while (computer.size() < 3) {
            int randomNumber = Randoms.pickNumberInRange(1, 9);
            if (!computer.contains(randomNumber)) {
                computer.add(randomNumber);
            }
        }
        return computer;
    }

    private static void playGame(List<Integer> computer) {
        boolean gameWon = false;

        while (!gameWon) {
            System.out.print("숫자를 입력해주세요 : ");
            String input = Console.readLine();

            List<Integer> userNumbers = parseInput(input);
            validateInput(userNumbers);

            int strikes = countStrikes(computer, userNumbers);
            int balls = countBalls(computer, userNumbers);

            printResult(balls, strikes);

            if (strikes == 3) {
                System.out.println("3개의 숫자를 모두 맞히셨습니다! 게임 종료");
                gameWon = true;
            }
        }
    }

    private static List<Integer> parseInput(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("입력이 비어있습니다.");
        }

        List<Integer> numbers = new ArrayList<>();
        for (char c : input.toCharArray()) {
            if (!Character.isDigit(c)) {
                throw new IllegalArgumentException("숫자만 입력 가능합니다.");
            }
            numbers.add(c - '0');
        }
        return numbers;
    }

    private static void validateInput(List<Integer> numbers) {
        if (numbers.size() != 3) {
            throw new IllegalArgumentException("3자리 숫자를 입력해야 합니다.");
        }

        for (int num : numbers) {
            if (num < 1 || num > 9) {
                throw new IllegalArgumentException("1부터 9까지의 숫자만 입력 가능합니다.");
            }
        }

        if (numbers.get(0).equals(numbers.get(1)) ||
            numbers.get(0).equals(numbers.get(2)) ||
            numbers.get(1).equals(numbers.get(2))) {
            throw new IllegalArgumentException("서로 다른 숫자를 입력해야 합니다.");
        }
    }

    private static int countStrikes(List<Integer> computer, List<Integer> user) {
        int strikes = 0;
        for (int i = 0; i < 3; i++) {
            if (computer.get(i).equals(user.get(i))) {
                strikes++;
            }
        }
        return strikes;
    }

    private static int countBalls(List<Integer> computer, List<Integer> user) {
        int balls = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i != j && computer.get(i).equals(user.get(j))) {
                    balls++;
                }
            }
        }
        return balls;
    }

    private static void printResult(int balls, int strikes) {
        if (balls == 0 && strikes == 0) {
            System.out.println("낫싱");
        } else if (balls > 0 && strikes == 0) {
            System.out.println(balls + "볼");
        } else if (balls == 0 && strikes > 0) {
            System.out.println(strikes + "스트라이크");
        } else {
            System.out.println(balls + "볼 " + strikes + "스트라이크");
        }
    }

    private static boolean askRestart() {
        System.out.println("게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요.");
        String input = Console.readLine();

        if (input.equals("1")) {
            return true;
        } else if (input.equals("2")) {
            return false;
        } else {
            throw new IllegalArgumentException("1 또는 2를 입력해야 합니다.");
        }
    }
}
