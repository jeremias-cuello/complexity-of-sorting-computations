public class Vector {
    int[] data;

    public Vector(int size) {
        data = new int[size];
    }

    public void selectionSort() {
        for (int index = 0; index < this.data.length - 1; index++) {
            int minIndex = index;

            for (int indexAfter = index + 1; indexAfter < this.data.length; indexAfter++) {
                if (this.data[indexAfter] < this.data[minIndex]) {
                    minIndex = indexAfter;
                }
            }

            if (minIndex != index) {
                this.swap(index, minIndex);
            }
        }
    }

    public void insertionSort() {
        for (int index = 1; index < this.data.length; index++) {
            int valueCurrent = this.data[index];
            int indexBefore = index - 1;

            while (indexBefore >= 0 && this.data[indexBefore] > valueCurrent) {
                this.data[indexBefore + 1] = this.data[indexBefore];
                indexBefore--;
            }

            this.data[indexBefore + 1] = valueCurrent;
        }
    }

    public void bubbleSort() {
        boolean swapped;
        int lastIndexUnsorted = this.data.length - 1;

        do {
            swapped = false;

            for (int index = 0; index < lastIndexUnsorted; index++) {
                if (this.data[index] > this.data[index + 1]) {
                    this.swap(index, index + 1);
                    swapped = true;
                }
            }

            lastIndexUnsorted--;

        } while (swapped);
    }

    private void swap(int i, int j) {
        int temp = this.data[i];
        this.data[i] = this.data[j];
        this.data[j] = temp;
    }

    public static Vector generateRandom(int size, int min, int max) {
        Vector vector = new Vector(size);

        for (int index = 0; index < vector.data.length; index++) {
            vector.data[index] = (int) (Math.random() * (max - min + 1)) + min;
        }

        return vector;
    }

    public static Vector generateOrdered(int size) {
        Vector vector = new Vector(size);

        for (int index = 0; index < size; index++) {
            vector.data[index] = index;
        }

        return vector;
    }

    public static Vector generateReverseOrdered(int size) {
        Vector vector = new Vector(size);

        for (int index = 0; index < size; index++) {
            vector.data[index] = size - index;
        }

        return vector;
    }

    public void print() {
        for (int index = 0; index < this.data.length; index++) {
            System.out.print(this.data[index] + " ");
        }

        System.out.println();
    }
}
