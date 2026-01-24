import java.util.List;
import java.util.ArrayList;

public class VendingMachine {
  public static final int MAX_NUM_OF_QUARTERS = 125;
  public static final int MAX_NUM_OF_LOONIES = 100;
  public static final int MAX_NUM_OF_TOONIES = 100;

  private boolean isMachineOn;
  private boolean isModeAdmin;
  private int adminCode;
  private List<Item> items;
  private double totalAmountMade;
  private double totalCoinBalance;
  private int numOfQuarters;
  private int numOfLoonies;
  private int numOfToonies;
  private int numOfSuccessfulTransactions;
  private List<Transaction> successfulTransactions;

  public VendingMachine(
      int adminCode, int numOfQuartersAdded, int numOfLooniesAdded, int numOfTooniesAdded) {
    StringBuilder errors = new StringBuilder();

    if (!Utils.isAdminCodeValid(adminCode)) {
      errors.append(Messages.getMessage("invalidAdminCode")).append(" ");
    }

    if (!Utils.isNumOfQuartersAddedValid(numOfQuartersAdded, 0)) {
      errors.append(Messages.getMessage("invalidNumOfQuartersAdded")).append(" ");
    }

    if (!Utils.isNumOfLooniesAddedValid(numOfLooniesAdded, 0)) {
      errors.append(Messages.getMessage("invalidNumOfLooniesAdded")).append(" ");
    }

    if (!Utils.isNumOfTooniesAddedValid(numOfTooniesAdded, 0)) {
      errors.append(Messages.getMessage("invalidNumOfTooniesAdded")).append(" ");
    }

    if (!errors.isEmpty()) {
      throw new IllegalArgumentException(errors.toString().trim());
    }

    this.isMachineOn = true;
    this.isModeAdmin = false;
    this.adminCode = adminCode;
    this.items = new ArrayList<>();
    this.totalAmountMade = 0;
    this.numOfQuarters = numOfQuartersAdded;
    this.numOfLoonies = numOfLooniesAdded;
    this.numOfToonies = numOfTooniesAdded;
    this.numOfSuccessfulTransactions = 0;
    this.successfulTransactions = new ArrayList<>();
  }
}
