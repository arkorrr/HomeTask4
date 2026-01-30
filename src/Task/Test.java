package Task;

import Task.Exceptions.ATMException;

public class Test {
    public static void main(String[] args) {
        Bank bank = new Bank(2);

        ATM atm1 = bank.getATM(0);
        atm1.initializeATM(100, 5000, 10, new Banknote[]{
                new Banknote(100, 10),
                new Banknote(200, 5),
                new Banknote(500, 2),
                new Banknote(1000, 1)
        });

        ATM atm2 = bank.getATM(1);
        atm2.initializeATM(100, 5000, 10, new Banknote[]{
                new Banknote(100, 20),
                new Banknote(200, 10),
                new Banknote(500, 5),
                new Banknote(1000, 2)
        });

        System.out.println("Общая сумма в сети: " + bank.getTotalInNetwork());

        try
        {
            atm1.deposit(200, 1);
            atm1.withdraw(700);

        } catch (ATMException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("Остаток в сети: " + bank.getTotalInNetwork());
    }
}
