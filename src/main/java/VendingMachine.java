import java.util.ArrayList;

public class VendingMachine {
  private boolean isMachineOn;
  private boolean isModeAdmin;
  private int adminCode;
  private ArrayList<Item> items;
  private double totalAmountMade;
  private double totalCoinBalance;
  private int numOfQuarters;
  private int numOfLoonies;
  private int numOfToonies;
  private int numOfSuccessfulTransactions;
  private ArrayList<Transaction> successfulTransactions;
}
