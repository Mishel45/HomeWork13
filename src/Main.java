//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


import java.time.LocalDate;

public class Main {
    public static void checkingLeapYear(int year) {
        if (year > 1584 && year % 4 == 0 && year % 100 != 0 || year % 400 == 0 && year > 1584) {
            System.out.println(year + " год високосный");
        } else {
            System.out.println(year + " год не високосный");
        }
    }

    public static void checkingOS(int clientOS, int clientDeviceYear) {
        int currentYear = LocalDate.now().getYear();
        if (clientOS == 0 && clientDeviceYear == currentYear) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 0 && clientDeviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear == currentYear) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        }
    }
    public static int calculationDays ( int deliveryDistance, int delivery ){
        if (deliveryDistance < 20 && deliveryDistance >= 0) {
            delivery = delivery;
        }else if (deliveryDistance < 60 && deliveryDistance >= 20) {
            delivery = delivery + 1;
        } else if (deliveryDistance < 100 && deliveryDistance >= 60) {
            delivery = delivery + 2;
        } else {
            delivery = delivery + 3;
        }
        return delivery;
    }

    public static void main(String[] args) {
        System.out.println("Уважаемый наставник представляю Вашему вниманию домашнее задание "
                + "к уроку за 12 марта 2026г. ");
        System.out.println();

        System.out.println("Задача №1 ");
        int year = 2021;
        checkingLeapYear(year);

        System.out.println();
        System.out.println("Задача №2 ");
        int clientOS = 0;
        int clientDeviceYear = 2015;
        checkingOS(clientOS, clientDeviceYear);


        System.out.println();
        System.out.println("Задача №3 ");
        int deliveryDistance = 95;
        int delivery = 1;
        delivery = calculationDays(deliveryDistance, delivery);
        if (delivery == 4) {
            System.out.println("На такое расстояние доставки нет");;
        }else {
            System.out.println("Потребуется дней: " + delivery);
        }


    }
}