package Task;

import Task.Exceptions.InsufficientFundsException;
import Task.Exceptions.InvalidAmountException;
import Task.Exceptions.TooManyBanknotesException;

import java.util.Arrays;

public class ATM
{
    private int id;
    private Banknote[] banknotes;
    private int minAmount;
    private int maxAmount;
    private int maxBanknotes;

    public ATM()
    {
        this.banknotes = new Banknote[]
        {
            new Banknote(100, 0),
            new Banknote(200, 0),
            new Banknote(500, 0),
            new Banknote(1000, 0)
        };
        this.minAmount = 0;
        this.maxAmount = 0;
        this.maxBanknotes = 0;
    }

    public void initializeATM(int minAmount, int maxAmount, int maxBanknotes, Banknote[] notes)
    {
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
        this.maxBanknotes = maxBanknotes;
        this.banknotes = notes;
        Arrays.sort(this.banknotes, (a, b) -> b.getDenomination() - a.getDenomination());
    }

    public int getTotal()
    {
        int sum = 0;
        for (Banknote b : banknotes)
        {
            sum += b.getTotal();
        }
        return sum;
    }

    public void deposit(int denomination, int count)
    {
        for (Banknote b : banknotes)
        {
            if(b.getDenomination() == denomination)
            {
                b.addCount(count);
                System.out.println("Успешно пополнен банкомат на " + count * denomination);
                return;
            }
        }
        System.out.println("Неподдерживаемый номинал: " + denomination);
    }

    public void withdraw(int amount) throws InvalidAmountException, InsufficientFundsException, TooManyBanknotesException
    {
        if (amount < minAmount || amount > maxAmount)
        {
            throw new InvalidAmountException("Сумма должна быть между " + minAmount + " и " + maxAmount);
        }
        if (amount > getTotal())
        {
            throw new InsufficientFundsException("Недостаточно средств в банкомате");
        }

        int remaining = amount;
        int totalNotes = 0;

        System.out.println("Выдано:");

        int sum = 0;
        for (Banknote b : banknotes)
        {
            int available = b.getCount();
            int needed = remaining / b.getDenomination();
            int used = Math.min(needed, available);

            if(used > 0)
            {
                System.out.println(b.getDenomination() + " грн × " + used);
                remaining -= used * b.getDenomination();
                sum += used * b.getDenomination();
                totalNotes += used;
                b.removeCount(used);
            }
        }
        if(remaining > 0)
        {
            throw new InsufficientFundsException("Не удалось подобрать нужные купюры");
        }
        if (totalNotes > maxBanknotes)
        {
            throw new TooManyBanknotesException("Превышен лимит количества купюр");
        }
        System.out.println("Общая выданая сумма: " + sum);
    }


}
