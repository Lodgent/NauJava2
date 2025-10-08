package org.example;
import java.util.Arrays;

public class ArrayProcessor {

    public int[] generateRandomArray(int size, int min, int max) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = (int) (Math.random() * (max + (Math.abs(min)))) + min; // числа от -10 до 10
        }
        return array;
    }

    public int findLastPositive(int[] array) {
        int lastPositive = -1;
        for (int element : array) {
            if (element > 0) {
                lastPositive = element;
            }
        }
        return lastPositive;
    }

    public void printArray(int[] array) {
        System.out.println("Массив: " + Arrays.toString(array));
    }

    public void printResult(int lastPositive) {
        System.out.println("Последний положительный элемент: " + lastPositive);
    }
}