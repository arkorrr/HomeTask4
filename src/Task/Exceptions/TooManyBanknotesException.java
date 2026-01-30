package Task.Exceptions;

public class TooManyBanknotesException extends ATMException
{
    public TooManyBanknotesException(String message)
    {
        super(message);
    }
}
