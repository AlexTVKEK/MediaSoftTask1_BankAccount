import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;

public class BankAccount
{
    private String holderName;
    private int accountBalance;
    private final LocalDateTime dateOfCreation;
    private boolean isLockedStatus = false;
    private final String accountNumber;

    public BankAccount(String holderName)
    {
        this.holderName = holderName;
        this.accountBalance = 0;
        this.dateOfCreation = LocalDateTime.now();

        Random rand = new Random();
        this.accountNumber = String.format("%08d", rand.nextInt(100_000_000));
    }

    public String getHolderName()
    {
        return holderName;
    }

    public void setHolderName(String holderName)
    {
        this.holderName = holderName;
    }

    public int getAccountBalance()
    {
        return accountBalance;
    }

    public LocalDateTime getDateOfCreation()
    {
        return dateOfCreation;
    }

    public boolean isLockedStatus()
    {
        return isLockedStatus;
    }

    public void setLockedStatus(boolean lockedStatus)
    {
        this.isLockedStatus = lockedStatus;
    }

    public String getAccountNumber()
    {
        return accountNumber;
    }


    public boolean deposit(int amount)
    {
        if (isLockedStatus) return false;
        if (amount <= 0) return false;

        this.accountBalance += amount;
        return true;
    }

    public boolean withdraw(int amount)
    {
        if (isLockedStatus) return false;
        if (amount <= 0) return false;
        if (amount > this.accountBalance) return false; // Проверка из пункта 4 ТЗ

        this.accountBalance -= amount;
        return true;
    }

    public boolean transfer(BankAccount otherAccount, int amount)
    {
        if (otherAccount == null || this == otherAccount) return false;
        if (isLockedStatus) return false;

        if (this.withdraw(amount))
        {
            if (otherAccount.deposit(amount))
            {
                return true;
            } else
            {
                this.accountBalance += amount;
            }
        }
        return false;
    }

    @Override
    public String toString()
    {
        return "BankAccount{" +
                "номер='" + accountNumber + '\'' +
                ", владелец='" + holderName + '\'' +
                ", баланс=" + accountBalance +
                ", создан=" + dateOfCreation +
                ", заблокирован=" + isLockedStatus +
                '}';
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount account = (BankAccount) o;
        return Objects.equals(accountNumber, account.accountNumber);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(accountNumber);
    }
}