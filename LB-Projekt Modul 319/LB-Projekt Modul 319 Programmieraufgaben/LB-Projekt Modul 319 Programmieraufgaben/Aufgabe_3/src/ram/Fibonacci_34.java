package ram;

public class Fibonacci_34 {
    public static void main(String[] args) {
        // Setze die gewünschte Position der Fibonacci-Zahl auf 34
        int n = 34;

        // Rufe die Fibonacci-Methode auf und gib das Ergebnis auf der Konsole aus
        System.out.println("Die " + n + ". Fibonacci-Zahl ist: " + berechneFibonacci(n));
    }

    // Methode zur Berechnung der n-ten Fibonacci-Zahl
    static int berechneFibonacci(int n) {
        // Initialisiere die ersten beiden Fibonacci-Zahlen
        int a = 0;
        int b = 1;

        // Spezialfall für n = 0 und n = 1
        if (n == 0) {
            return a;
        } else if (n == 1) {
            return b;
        }

        // Berechne die n-te Fibonacci-Zahl durch Iteration
        for (int i = 2; i <= n; i++) {
            int temp = a + b;
            a = b;
            b = temp;
        }

        // Gib die n-te Fibonacci-Zahl zurück
        return b;
    }
}