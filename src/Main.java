public class Main
{
    public static void main(String[] args)
    {
        BankAccount account1 = new BankAccount("Дмитрий");
        BankAccount account2 = new BankAccount("Елена");

        System.out.println("Дмитрий вносит 5000: " + account1.deposit(5000));
        System.out.println("Елена пытается снять 800: " + account2.withdraw(800));

        System.out.println("Перевод 2300 от Дмитрия к Елене: " + account1.transfer(account2, 2300));
        System.out.println("Елена успешно снимает 1200: " + account2.withdraw(1200));

        account1.setLockedStatus(true);
        System.out.println("Дмитрий пытается снять 500 со своего заблокированного счета: " + account1.withdraw(500));

        System.out.println("\n--- Итоговое состояние счетов ---");
        System.out.println(account1);
        System.out.println(account2);
    }
}