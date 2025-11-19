import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Finder {
    public String[] regExpressions = new String[]{".*( я | мне | моё ).*",
            ".*(мор(е|я|ю|ем)) .*", ".*(муза) .*", ".*(любовь) .*",
            ".*ветры.*веют.*", ".*(друзья) .*", ".*(поэт) .*", ".*взор.*(вс)?тревожит.*" };
    public String filename = "C:\\Users\\user\\IdeaProjects\\Pushkin\\src\\main\\java\\pushkin.txt";
    private static int expressionsCount = 5; // сколько строчек считываем по условию
    public static String emptyLine = "-"; // типа чем заполняем пустые строки

    public void run() throws FileNotFoundException {
        int[] counts = new int[regExpressions.length]; // сколько строк подошло под каждую регулярку
        Scanner scanner = new Scanner((new File(filename)));
        int stringNumb = 0;
        String[][] suitableLines = new String[regExpressions.length][expressionsCount];
        int[][] numbSuitLine = new int[regExpressions.length][expressionsCount];
        fillArray(suitableLines); // начала пусть будут прочерки

        while (scanner.hasNextLine()) {
            String str = scanner.nextLine();
            stringNumb++;
            for (int i = 0; i < regExpressions.length; ++i) {
                if (Pattern.matches(regExpressions[i], str)) {
                    if (counts[i] < 5) {
                        counts[i]++;
                        for (int j = 0; j < 5; ++j) {
                            if (suitableLines[i][j].equals(emptyLine)) {
                                suitableLines[i][j] = str;
                                numbSuitLine[i][j] = stringNumb;
                                break;
                            }
                        }
                    }
                }
            }
        }
        for (int i = 0; i < regExpressions.length; ++i) {
            System.out.printf("\"%s\" :\n", regExpressions[i]);
            for (int j = 0; j < suitableLines[i].length; ++j) {
                System.out.println(numbSuitLine[i][j] + " " + suitableLines[i][j]);
            }
            System.out.println();
        }
    }
    public void fillArray(String[][] array) {
        for (String[] strings : array) {
            Arrays.fill(strings, emptyLine);
        }
    }
}
