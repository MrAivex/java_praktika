package nomer_3;

import java.util.Arrays;

public class SortedStringArray {
    private String[] array;
    private int size;

    public SortedStringArray(int initialCapacity) {
        this.array = new String[initialCapacity];
        this.size = 0;
    }

    public SortedStringArray() {
        this(10);
    }

    public void add(String element) {
        if (size == array.length) {
            array = Arrays.copyOf(array, array.length * 2);
        }

        int insertIndex = size;
        for (int i = 0; i < size; i++) {
            if (array[i].length() > element.length()) {
                insertIndex = i;
                break;
            }
        }

        for (int i = size; i > insertIndex; i--) {
            array[i] = array[i - 1];
        }

        array[insertIndex] = element;
        size++;
    }

    public String getMax() {
        return array[size - 1];
    }

    public double getAverageLength() {
        int totalLength = 0;
        for (int i = 0; i < size; i++) {
            totalLength += array[i].length();
        }
        return (double) totalLength / size;
    }

    public int size() {
        return size;
    }

    public String[] toArray() {
        return Arrays.copyOf(array, size);
    }

    @Override
    public String toString() {
        return Arrays.toString(toArray());
    }

    public static void main(String[] args) {
        SortedStringArray ssa = new SortedStringArray();

        ssa.add("кот");
        ssa.add("слониха");
        ssa.add("мышь");
        ssa.add("бегемот");

        System.out.println("Массив: " + ssa);
        System.out.println("Максимальный: " + ssa.getMax());
        System.out.printf("Средняя длина: %.2f\n", ssa.getAverageLength());
        System.out.println("Количество: " + ssa.size());
    }
}