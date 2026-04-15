import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        int n1 = 4;
        int n2 = 6;
        //no1
        System.out.println("\nSeries for n = " + n1 + ": " + generateSeries(n1));
        //no2
        System.out.println(formatNumber("2500000.90"));

        //no4
        System.out.println(countUniqueChars("STRESS"));
        //no 5
        bouncingBall(10);


    }

    // jawaban no 1
    public static List<Integer> generateSeries(int n) {
        List<Integer> primes = generatePrimes(n);
        List<Integer> result = new ArrayList<>();

        result.add(0);

        for (int i = 1; i < n; i++) {
            int sum = result.get(i - 1) + primes.get(i - 1);
            result.add(sum);
        }

        return result;
    }

    public static List<Integer> generatePrimes(int n) {
        List<Integer> primes = new ArrayList<>();
        int num = 2;

        while (primes.size() < n) {
            if (isPrime(num)) {
                primes.add(num);
            }
            num++;
        }

        return primes;
    }

    public static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }


    //jawaban no 2
    public static String formatNumber(String input) {
        String integerPart;
        String decimalPart;

        if (input.contains(".")) {
            String[] parts = input.split("\\.");
            integerPart = parts[0];
            decimalPart = parts[1];
        } else {
            integerPart = input;
            decimalPart = "00";
        }

        if (decimalPart.length() == 0) {
            decimalPart = "00";
        } else if (decimalPart.length() == 1) {
            decimalPart = decimalPart + "0";
        } else if (decimalPart.length() > 2) {
            decimalPart = decimalPart.substring(0, 2);
        }

        StringBuilder formattedInt = new StringBuilder();
        int count = 0;

        for (int i = integerPart.length() - 1; i >= 0; i--) {
            formattedInt.append(integerPart.charAt(i));
            count++;

            if (count == 3 && i != 0) {
                formattedInt.append(",");
                count = 0;
            }
        }

        formattedInt.reverse();

        return formattedInt.toString() + "." + decimalPart;
    }

    // jawaban no 4
    public static int countUniqueChars(String input) {
        input = input.toUpperCase();

        Set<Character> uniqueChars = new HashSet<>();

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c != ' ') {
                uniqueChars.add(c);
            }
        }

        return uniqueChars.size();
    }

    // jawaban no 5
    public static void bouncingBall(double height) {
        List<Double> series = new ArrayList<>();
        double current = height;

        while (current > 0.5) {
            series.add(current);
            current = current / 2;
        }

        System.out.println("Deret pantulan: " + series);

        System.out.println("Jumlah pantulan: " + series.size());

        double total = 0;
        for (double h : series) {
            total += h;
        }
        System.out.println("Total tinggi: " + total);
    }
}