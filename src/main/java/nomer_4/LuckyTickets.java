package nomer_4;

public class LuckyTickets {
    public static void main(String[] args) {
        int count = 0;

        for (int i = 1; i <= 999999; i++) {
            // Разбиваем число на цифры
            int firstHalf = i / 1000;        // Первые три цифры
            int secondHalf = i % 1000;       // Последние три цифры

            // Сумма цифр первой половины
            int sum1 = sumOfDigits(firstHalf);

            // Сумма цифр второй половины
            int sum2 = sumOfDigits(secondHalf);

            if (sum1 == sum2) {
                count++;
            }
        }

        System.out.println("Количество счастливых билетиков: " + count);
    }

    // Метод для вычисления суммы цифр числа
    private static int sumOfDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
}