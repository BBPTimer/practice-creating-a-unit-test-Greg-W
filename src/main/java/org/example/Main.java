package org.example;

public class Main {
    public static void main(String[] args) {

    }

    public static double average(int[] intArray) {
        if(intArray.length == 0) {
            return 0;
        }
        double sum = 0;
        for(int number : intArray) {
            sum += number;
        }
        return sum / intArray.length;
    }
}
