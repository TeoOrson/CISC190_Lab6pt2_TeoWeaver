/**
 * BankAccount stores a savings account's balance and monthly interest rate,
 * and tracks the total deposits, withdrawals and interest over time.
 *
 * @author Teo Weaver, dweaver006@student.sdccd.edu
 * @version v1.0
 * @since 12/2/2026
 */
public class BankAccount
{
    /** the current balance */
    private double balance;
    /** the total amount deposited */
    private double deposit;
    /** the total amount withdrawn */
    private double withdraw;
    /** the total interest earned */
    private double interest;
    /** the monthly interest rate (annual rate divided by 12) */
    private double monthlyIntRate;

    /**
     * No-arg constructor - sets monthlyIntRate to 4.4 percent / 12. Java will set all other fields to 0.
     */
    public BankAccount()
    {
        monthlyIntRate = 0.044 / 12;
    }

    /**
     * Constructor that sets the starting balance (whole dollars) and interest rate.
     * @param inBalance the starting balance in whole dollars
     * @param intRate the annual interest rate as a percent (ie 4.4 for 4.4%)
     */
    public BankAccount(int inBalance, double intRate)
    {
        balance = inBalance;
        monthlyIntRate = intRate / 100 / 12;
    }

    /**
     * Constructor that sets the starting balance (currency) and interest rate.
     * @param inBalance the starting balance in dollars and cents
     * @param intRate the annual interest rate as a percent (ie 4.4 for 4.4%)
     */
    public BankAccount(double inBalance, double intRate)
    {
        balance = inBalance;
        monthlyIntRate = intRate / 100 / 12;
    }

    /**
     * Adds a deposit (dollars and cents) to the balance and the deposit total.
     * @param add the amount to deposit
     */
    public void makeDeposit(double add)
    {
        balance += add;
        deposit += add;
    }

    /**
     * Adds a deposit (whole dollars) to the balance and the deposit total.
     * @param add the amount to deposit
     */
    public void makeDeposit(int add)
    {
        balance += add;
        deposit += add;
    }

    /**
     * Subtracts a withdrawal (dollars and cents) from the balance and adds it to the withdraw total.
     * @param sub the amount to withdraw
     */
    public void makeWithdraw(double sub)
    {
        balance -= sub;
        withdraw += sub;
    }

    /**
     * Subtracts a withdrawal (whole dollars) from the balance and adds it to the withdraw total.
     * @param sub the amount to withdraw
     */
    public void makeWithdraw(int sub)
    {
        balance -= sub;
        withdraw += sub;
    }

    /**
     * Calculates the monthly interest and adds it to the balance,
     * only if the balance is greater than 0 (no negative interest).
     */
    public void calcInterest()
    {
        if (balance > 0)
        {
            double monthlyInterest = balance * monthlyIntRate;
            balance += monthlyInterest;
            interest += monthlyInterest;
        }
    }

    /**
     * Gets the current balance.
     * @return the current balance
     */
    public double getBalance()
    {
        return balance;
    }

    /**
     * Gets the total amount deposited.
     * @return the total deposits
     */
    public double getDeposit()
    {
        return deposit;
    }

    /**
     * Gets the total amount withdrawn.
     * @return the total withdrawals
     */
    public double getWithdraw()
    {
        return withdraw;
    }

    /**
     * Gets the total interest earned.
     * @return the total interest
     */
    public double getInterest()
    {
        return interest;
    }
}
