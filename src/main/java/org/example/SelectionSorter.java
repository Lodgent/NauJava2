package org.example;
import java.util.ArrayList;
import java.util.List;

public class SelectionSorter {
    public static void main(String[] args) {
        // 2 задание
        System.out.println("Задание №2");
        SelectionSorter sorter = new SelectionSorter();
        List<Double> randomList = sorter.generateRandomList(10);
        sorter.printList(randomList, "Исходный список");
        sorter.selectionSort(randomList);
        sorter.printList(randomList, "Отсортированный список");
    }

    public List<Double> generateRandomList(int size) {
        List<Double> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add(Math.random() * 100);
        }
        return list;
    }

    public void selectionSort(List<Double> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(j) < list.get(minIndex)) {
                    minIndex = j;
                }
            }
            // Обмен элементов
            double temp = list.get(i);
            list.set(i, list.get(minIndex));
            list.set(minIndex, temp);
        }
    }

    public void printList(List<Double> list, String message) {
        System.out.println(message + ": " + list);
    }
}
