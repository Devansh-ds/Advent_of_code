import java.io.BufferedReader;
import java.io.FileReader;

public class First {

    private static Long total = 0L;
    public static void main(String[] args) {
        String filePath = "input.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            String[] inputList = line.split(",");
            
            for (String range: inputList) {
                String[] temp = range.split("-");
                parseRange(temp[0], temp[1]);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Total: " + total);
    }

    private static void parseRange(String start, String end) {
        System.out.println("Start: " + start + ", end: " + end);
        Long baseStart = Long.parseLong(start);
        Long baseEnd = Long.parseLong(end);

        if (start.length() == 1 && end.length() == 1) return;

        // convert start and end to even length
        Long minStart, minEnd;
        if (start.length() % 2 != 0) {
            minStart = (long) Math.pow(10, start.length() / 2);
        } else {
            minStart =  Long.valueOf(start.substring(0, start.length() / 2));
        }
        if (end.length() % 2 != 0) {
            minEnd = (long) Math.pow(10, end.length() / 2);
            minEnd--;
        } else {
            minEnd = Long.valueOf(end.substring(0, end.length() / 2));
        }

        if (minStart > minEnd) return;
        System.out.println("MinStart: " + minStart + ", MinEnd: " + minEnd);

        for (Long val = minStart; val <= minEnd; val++) {
            Long tempVal = val + val * ((long) Math.pow(10, val.toString().length()));
            System.out.println("Id to check: " + tempVal);

            if (tempVal >= baseStart && tempVal <= baseEnd) {
                System.out.println("Invalid id found!: " + tempVal);
                total += tempVal;
            }
        }

        System.out.println();
        
    }
}