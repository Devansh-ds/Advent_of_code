
import java.io.BufferedReader;
import java.io.FileReader;

public class First {

    private static Integer count = 0;
    private static Integer startDial = 50;
    public static void main(String[] args) {
        String filePath = "Day-1/input.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                parseEachLine(line);
            }
        } catch (Exception e) {
            System.out.println("Exception occured: " + e.getMessage());
        }

        System.out.println("Count: " + count);
    }

    private static void parseEachLine(String line) {
        if (line.charAt(0) == 'L') {
            parseLeft(line.substring(1));
        } else if (line.charAt(0) == 'R') {
            parseRight(line.substring(1));
        } else {
            System.out.println("Wrong line: " + line);
        }
    }

    private static void parseLeft(String line) {
        Integer num = Integer.parseInt(line);

        int firstZero = startDial;
        if (firstZero == 0) firstZero = 100;

        if (firstZero <= num) {
            count += 1 + (num - firstZero) / 100;
        }

        startDial = (startDial - (num % 100) + 100) % 100;
    }

    // 97, 98, 99, 0, 1, 2, 3, 4

    private static void parseRight(String line) {
        Integer num = Integer.parseInt(line);

        int firstZero = (100 - startDial) % 100;
        if (firstZero == 0) firstZero = 100;

        if (firstZero <= num) {
            count += 1 + (num - firstZero) / 100;
        }
    
        startDial = (startDial + (num % 100)) % 100;
    }
}