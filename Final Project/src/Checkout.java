import java.time.LocalDate;

public class Checkout {
    private int id;
    private int userId;
    private String borrowerName;
    private String equipmentName;
    private LocalDate checkoutTime;
    private LocalDate expectedReturnDate;
    private LocalDate actualReturnDate;

    public Checkout(int id, int userId, String borrowerName, String equipmentName, LocalDate checkoutTime, LocalDate expectedReturnDate, LocalDate actualReturnDate) {
        this.id = id;
        this.userId = userId;
        this.borrowerName = borrowerName;
        this.equipmentName = equipmentName;
        this.checkoutTime = checkoutTime;
        this.expectedReturnDate = expectedReturnDate;
        this.actualReturnDate = actualReturnDate;
    }

    public Boolean isReturned() {
        return actualReturnDate != null;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public LocalDate getCheckoutTime() {
        return checkoutTime;
    }

    public LocalDate getExpectedReturnDate() {
        return expectedReturnDate;
    }

    public LocalDate getActualReturnDate() {
        return actualReturnDate;
    }
}
