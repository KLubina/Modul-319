package ram;

public class Bubble_Sort {
    public static void main(String[] args) {
        // Array zum Sortieren
        int[] array = {64, 34, 25, 12, 22, 11, 90};

        // Rufe die Methode zum Sortieren auf
        bubbleSort(array);

        // Gib das sortierte Array auf der Konsole aus
        System.out.println("Sortiertes Array:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }

    // Methode für den Bubble-Sort-Algorithmus
    static void bubbleSort(int[] arr) {
        int n = arr.length;

        // Äußere Schleife für die Anzahl der Durchläufe
        for (int i = 0; i < n - 1; i++) {
            // Innere Schleife für den Vergleich und Austausch
            for (int j = 0; j < n - i - 1; j++) {
                // Vergleiche benachbarte Elemente und tausche, wenn sie in falscher Reihenfolge sind
                if (arr[j] > arr[j + 1]) {
                    // Tausche arr[j] und arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}