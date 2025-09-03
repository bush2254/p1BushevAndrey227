import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");
        //Задание 1
        double rubles = 30002.7;
        double rateUSD =78.5;
        double dollars= rubles/rateUSD;
        System.out.println(String.format("У вас на счету %s рублей. В долларах это %s долларов. Так держать!", rubles, dollars));


        //Задание 2
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Задание 2");
        String weather;
        Scanner in = new Scanner(System.in);
        System.out.printf("Введите описаниеп погоды: ");//Дождь или Нет дождя
        weather = in.next();

        if (weather.equals("Дождь")) {
            System.out.println("Беру с собой зонт");
        }
        else {
            System.out.println("Иду на легке");
        }
        System.out.println("Люблю гулять!");

        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Задание 3");
        //Задание 3
        System.out.printf("Введите количество яиц в холодильнике:");
        int egg_count =in.nextInt();
        if (egg_count > 3){
            System.out.println("Рекомендую приготовить омлет");
        }
        else {
            System.out.println("Рекомендую позавтракать бутербродами.");
        }
        System.out.println("Приятного аппетита");
    }
}