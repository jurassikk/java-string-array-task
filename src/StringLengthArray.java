public class StringLengthArray {
    private String[] array;
    private int size; // текущее количество элементов

    public StringLengthArray() {
        this.array = new String[10];
        this.size = 0;
    }

    public void add(String str) {
        if (str == null) {
            throw new IllegalArgumentException("String cannot be null");
        }

        if (size == array.length) {
            String[] newArray = new String[array.length * 2];
            System.arraycopy(array, 0, newArray, 0, size);
            array = newArray;
        }

        array[size] = str;
        size++;

        sortByLength();
    }

    public String getMaxLengthString() {
        if (size == 0) {
            throw new RuntimeException("Array is empty");
        }
        return array[size - 1];
    }

    public double getAverageLength() {
        if (size == 0) {
            return 0.0;
        }
        int totalLength = 0;
        for (int i = 0; i < size; i++) {
            totalLength += array[i].length();
        }
        return (double) totalLength / size;
    }

    private void sortByLength() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (array[j].length() > array[j + 1].length()) {
                    String temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    // Для удобного теста
    public void printAll() {
        System.out.print("Элементы (по возрастанию длины): ");
        for (int i = 0; i < size; i++) {
            System.out.print("\"" + array[i] + "\" ");
        }
        System.out.println();
    }

    public int getSize() {
        return size;
    }
}