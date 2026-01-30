package Task;

public class Bank
{
    private ATM[] atms;

    public Bank(int atmCount)
    {
        atms = new ATM[atmCount];
        for (int i = 0; i < atmCount; i++)
        {
            atms[i] = new ATM();
        }
    }

    public ATM getATM(int id)
    {
        if (id < 0 || id >= atms.length)
        {
            throw new IllegalArgumentException("Нет банкомата с индексом " + id);
        }
        return atms[id];
    }

    public int getTotalInNetwork()
    {
        int sum = 0;
        for (ATM a : atms)
        {
            sum += a.getTotal();
        }
        return sum;
    }
}
