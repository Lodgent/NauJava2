package org.example;
import java.util.List;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // 1 задание
        System.out.println("Задание №1");
        var processor = new ArrayProcessor();
        var numArray = processor.generateRandomArray(50, -55,25);
        processor.printArray(numArray);
        processor.printResult(processor.findLastPositive(numArray));
        // 2 задание
        System.out.println("Задание №2");
        SelectionSorter sorter = new SelectionSorter();
        List<Double> randomList = sorter.generateRandomList(10);
        sorter.printList(randomList, "Исходный список");
        sorter.selectionSort(randomList);
        sorter.printList(randomList, "Отсортированный список");
        // 3 задание
        System.out.println("Задание №3");
    }
}

