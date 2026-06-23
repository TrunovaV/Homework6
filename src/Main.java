//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
        System.out.println("Задача 1");
        for (int i = 1; i < 11; i++) {
            System.out.println(i);
        }
        System.out.println("Задача 2");
        for (int i = 10; i > 0; i--) {
            System.out.println(i);
        }
        System.out.println("Задача 3");
        for (int i = 0; i < 17; i = i +2) {
            System.out.println(i);
        }
        System.out.println("Задача 4");
        for (int i = 10; i > -11; i--) {
            System.out.println(i);
        }
        System.out.println("Задача 5");
        for (int i = 1904; i < 2097; i = i +4) {
            System.out.println(i + " год является високосным");
        }
        System.out.println("Задача 6");
        for (int i = 7; i < 99; i = i + 7) {
            System.out.println(i);
        }
        System.out.println("Задача 7");
        for (int i = 1; i < 513; i = i * 2) {
            System.out.println(i);
        }
        System.out.println("Задача 8");
        int savings = 29000;
        int total = 0;
        for (int i = 1; i < 13; i++) {
            total = total + savings;
            System.out.println("Месяц " + i + " сумма накоплений равна " + total + " рублей");
        }
        System.out.println("Задача 9");
        int savings1 = 29000;
        int total1 = 0;
        for (int i = 1; i < 13; i++) {
            total1 = total1 + total1/100;
            total1 = total1 + savings1;
            System.out.println("Месяц " + i + " сумма накоплений равна " + total1 + " рублей");
        }
        System.out.println("Задача 10");
        int multiplier = 2;
        int product = 0;
        for (int i = 1; i < 11; i++ ) {
            product = product + multiplier;
            System.out.println("2 * " + i + " = " + product);
        }
    }
}