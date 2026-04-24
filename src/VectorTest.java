import org.junit.Before;
import org.junit.Test;

public class VectorTest {

    int SIZE = 200_000;
    Vector vectorRandom = null;
    Vector vectorOrdered = Vector.generateOrdered(SIZE);
    Vector vectorReverseOrdered = Vector.generateReverseOrdered(SIZE);

    @Before
    public void setUp() {
        System.out.println("Generating vectors...");
        this.vectorRandom = Vector.generateRandom(SIZE, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    @Test
    public void randomBubbleSort() {
        long timeInit = System.currentTimeMillis();
        vectorRandom.bubbleSort();
        long timeFinished = System.currentTimeMillis();
        long timeDiffered = timeFinished - timeInit;
        System.out.println("Tiempo de ejecucion de BUBBLE random: " + timeDiffered + " milisegundos");

        assert isOrdered(vectorRandom.data);
    }

    @Test
    public void randomSelectionSort() {
        long timeInit = System.currentTimeMillis();
        vectorRandom.selectionSort();
        long timeFinished = System.currentTimeMillis();
        long timeDiffered = timeFinished - timeInit;
        System.out.println("Tiempo de ejecucion de SELECTION random: " + timeDiffered + " milisegundos");

        assert isOrdered(vectorRandom.data);
    }

    @Test
    public void randomInsertionSort() {
        long timeInit = System.currentTimeMillis();
        vectorRandom.insertionSort();
        long timeFinished = System.currentTimeMillis();
        long timeDiffered = timeFinished - timeInit;
        System.out.println("Tiempo de ejecucion de INSERTION random: " + timeDiffered + " milisegundos");

        assert isOrdered(vectorRandom.data);
    }

    @Test
    public void worseCaseBubbleSort() {
        long timeInit = System.currentTimeMillis();
        vectorReverseOrdered.bubbleSort();
        long timeFinished = System.currentTimeMillis();
        long timeDiffered = timeFinished - timeInit;
        System.out.println("Tiempo de ejecucion de BUBBLE peor caso: " + timeDiffered + " milisegundos");

        assert isOrdered(vectorReverseOrdered.data);
    }

    @Test
    public void worseCaseInsertionSort() {
        long timeInit = System.currentTimeMillis();
        vectorReverseOrdered.insertionSort();
        long timeFinished = System.currentTimeMillis();
        long timeDiffered = timeFinished - timeInit;
        System.out.println("Tiempo de ejecucion de INSERTION peor caso: " + timeDiffered + " milisegundos");

        assert isOrdered(vectorReverseOrdered.data);
    }

    @Test
    public void worseCaseSelectionSort() {
        long timeInit = System.currentTimeMillis();
        vectorReverseOrdered.selectionSort();
        long timeFinished = System.currentTimeMillis();
        long timeDiffered = timeFinished - timeInit;
        System.out.println("Tiempo de ejecucion de SELECTION peor caso: " + timeDiffered + " milisegundos");

        assert isOrdered(vectorReverseOrdered.data);
    }

    @Test
    public void bestCaseSelectionSort() {
        long timeInit = System.currentTimeMillis();
        vectorOrdered.selectionSort();
        long timeFinished = System.currentTimeMillis();
        long timeDiffered = timeFinished - timeInit;
        System.out.println("Tiempo de ejecucion de SELECTION mejor caso: " + timeDiffered + " milisegundos");

        assert isOrdered(vectorOrdered.data);
    }

    @Test
    public void bestCaseBubbleSort() {
        long timeInit = System.currentTimeMillis();
        vectorOrdered.bubbleSort();
        long timeFinished = System.currentTimeMillis();
        long timeDiffered = timeFinished - timeInit;
        System.out.println("Tiempo de ejecucion de BUBBLE mejor caso: " + timeDiffered + " milisegundos");

        assert isOrdered(vectorOrdered.data);
    }

    @Test
    public void bestCaseInsertionSort() {
        long timeInit = System.currentTimeMillis();
        vectorOrdered.insertionSort();
        long timeFinished = System.currentTimeMillis();
        long timeDiffered = timeFinished - timeInit;
        System.out.println("Tiempo de ejecucion de INSERTION mejor caso: " + timeDiffered + " milisegundos");

        assert isOrdered(vectorOrdered.data);
    }

    private boolean isOrdered(int[] data) {
        for (int index = 0; index < data.length - 1; index++) {
            if (data[index] > data[index + 1]) {
                return false;
            }
        }

        return true;
    }
}
