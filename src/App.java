public class App {
    public static void main(String[] args) throws Exception {
        // Vector vector = Vector.generateRandom(1_000, -100, 100);
        Vector vector = new Vector(8);
        vector.data = new int[]{8, 7, 6, 5, 4, 3, 2, 1};

        System.out.println("Tiempo de ejecucion de SELECTION random: " + String.format("%9.2f", (double) 7.3265));

        // System.out.println("Original:");
        // vector.print();

        // vector.selectionSort();
        // System.out.println("Selection Sort:");
        // vector.print();

        vector.insertionSort();
        System.out.println("Insertion Sort:");
        vector.print();

        // vector.bubbleSort();
        // System.out.println("Bubble Sort:");
        // vector.print();
    }
}
