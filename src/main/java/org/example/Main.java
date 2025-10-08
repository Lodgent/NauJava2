package org.example;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // 1 задание
        var processor = new ArrayProcessor();
        var numArray = processor.generateRandomArray(50, -25,25);
        processor.printArray(numArray);
        processor.printResult(processor.findLastPositive(numArray));
    }
}

