package org.example;

public class Main {
    public static void main(String[] args) {

        MyTime time1 = new MyTime();
        System.out.println(time1);
        time1.setTime(25, 10, 11);
        time1.setTime(14, 75, 30);
        time1.setTime(2, 12, 80);
        System.out.println(time1);
        System.out.println("----------------------------------");

        MyTime time2 = new MyTime(0, 66, 10);
        System.out.println(time2);
        System.out.println("----------------------------------");

        MyTime time3 = new MyTime(23, 59, 58);
        System.out.println("Start: " + time3);
        time3.nextSecond();
        System.out.println("Next second: " + time3);
        time3.nextSecond();
        System.out.println("Next second: " + time3);
        time3.nextSecond();
        System.out.println("Next second: " + time3);
        time3.previousSecond();
        System.out.println("Previous second: " + time3);
        time3.previousSecond();
        System.out.println("Previous second: " + time3);
        System.out.println("----------------------------------");

        MyTime time4 = new MyTime(23, 58, 26);
        System.out.println("Start: " + time4);
        time4.nextMinute();
        System.out.println("Next minute: " + time4);
        time4.nextMinute();
        System.out.println("Next minute: " + time4);
        time4.nextMinute();
        System.out.println("Next minute: " + time4);
        time4.previousMinute();
        System.out.println("Previous minute: " + time4);
        time4.previousMinute();
        System.out.println("Previous minute: " + time4);
        System.out.println("----------------------------------");

        MyTime time5 = new MyTime(22, 5, 7);
        System.out.println("Start: " + time5);
        time5.nextHour();
        System.out.println("Next hour: " + time5);
        time5.nextHour();
        System.out.println("Next hour: " + time5);
        time5.nextHour();
        System.out.println("Next hour: " + time5);
        time5.previousHour();
        System.out.println("Previous hour: " + time5);
        time5.previousHour();
        System.out.println("Previous hour: " + time5);
        System.out.println("----------------------------------");
    }
}