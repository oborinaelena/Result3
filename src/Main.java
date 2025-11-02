import java.util.HashSet;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Количество строк: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // переход строки после ввода числа

        String maxString = "";
        int maxUniqueCount = -1;

        for (int i = 1; i <= n; i++) {
            System.out.print("Строка " + i + ": ");
            String line = scanner.nextLine();

            // Подсчет уникальных символов в строке
            HashSet<Character> uniqueChars = new HashSet<>();
            for (char ch : line.toCharArray()) {
                uniqueChars.add(ch);
            }

            if (uniqueChars.size() > maxUniqueCount) {
                maxUniqueCount = uniqueChars.size();
                maxString = line;
            }
        }

        System.out.println("Ответ: " + maxString);
    }
}