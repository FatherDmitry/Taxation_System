import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        System.out.println("Программа-помощник Индивидуального Предпринимателю лучшей системы налогооблажения\n");

        Scanner scanner = new Scanner(System.in);

        int earnings = 0;  // Доходы
        int spendings = 0; // Расходы

        while (true)
        {
            System.out.println("Выберите операцию и введите её номер:");
            System.out.println("1) Добавить новый доход");
            System.out.println("2) Добавить новый расход");
            System.out.println("3) Выбрать ситему налогооблажения");
            System.out.println("Введите 'end' для завершения программы");

            String input = scanner.nextLine();

            if ("end".equals(input))
            {
                break;
            }

            int operation = Integer.parseInt(input);

            switch (operation)
            {
                case 1:
                    System.out.println("Введите сумму дохода:");
                    String moneyStr = scanner.nextLine();
                    int money = Integer.parseInt(moneyStr);
                    if (money < 0)
                    {
                        System.out.println("Доход отрицательным быть не может!");
                    }
                    else
                    {
                        earnings += money;
                    }
                    break;

                case 2:
                    System.out.println("Введите сумму расхода:");
                    String payStr = scanner.nextLine();
                    int pay = Integer.parseInt(payStr);
                    if (pay < 0)
                    {
                        System.out.println("Расход отрицательным быть не может!");
                    }
                    else
                    {
                        earnings += pay;
                    }
                    break;

                case 3:
                    int tax6 = taxEarnings(earnings);
                    int tax15 = taxEarningsMinusSpendings(earnings, spendings);

                    System.out.println("Налог при УСН 6%: " + tax6 + " руб.");
                    System.out.println("Налог при УСН 'доходы минус расходы' 15%: " + tax15 + " руб.");

                    if (tax6 < tax15) {
                        System.out.println("Вам выгоднее УСН 6%");
                    } else if (tax15 < tax6) {
                        System.out.println("Вам выгоднее УСН 'доходы минус расходы'");
                    } else {
                        System.out.println("Обе системы дают одинаковый налог");
                    }
                    break;
            }
        }
    }

    // Налог по УСН 'доходы минус расходы' 15%
    public static int taxEarningsMinusSpendings(int earnings, int spendings) {
        int tax = (earnings - spendings) * 15 / 100;
        return Math.max(tax, 0);
    }

    // Налог по УСН 6%
    public static int taxEarnings(int earnings) {
        return earnings * 6 / 100;
    }
}