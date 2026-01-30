package Task;

public class Banknote
{
    private int denomination;
    private int count;

    public Banknote(int denomination, int count)
    {
        this.denomination = denomination;
        this.count = count;
    }

    public int getDenomination() {
        return denomination;
    }

    public int getCount() {
        return count;
    }

    public void addCount(int c)
    {
        count += c;
    }

    public void removeCount(int c)
    {
        count -= c;
    }

    public int getTotal()
    {
        return count * denomination;
    }
}
