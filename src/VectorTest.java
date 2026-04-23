import org.junit.Before;
import org.junit.Test;

public class VectorTest {

    Vector vector = null;

    @Before
    public void setUp() {
        this.vector = Vector.generateRandom(80_000, -100, 100);
    }

    @Test
    public void randomBubbleSort() {
        this.vector.bubbleSort();
        assert isOrdered(vector.data);
    }

    @Test
    public void randomInsertionSort() {
        this.vector.insertionSort();
        assert isOrdered(vector.data);
    }

    @Test
    public void randomSelectionSort() {
        this.vector.selectionSort();
        assert isOrdered(vector.data);
    }

    @Test
    public void worseCaseBubbleSort() {
        for (int index = 0; index < this.vector.data.length; index++) {
            this.vector.data[index] = this.vector.data.length - index;
        }

        this.vector.bubbleSort();
        assert isOrdered(vector.data);
    }

    @Test
    public void worseCaseInsertionSort() {
        for (int index = 0; index < this.vector.data.length; index++) {
            this.vector.data[index] = this.vector.data.length - index;
        }

        this.vector.insertionSort();
        assert isOrdered(vector.data);
    }

    @Test
    public void worseCaseSelectionSort() {
        for (int index = 0; index < this.vector.data.length; index++) {
            this.vector.data[index] = this.vector.data.length - index;
        }

        this.vector.selectionSort();
        assert isOrdered(vector.data);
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
