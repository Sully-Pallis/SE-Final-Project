public class Equipment {
    private int id;
    private String itemName;
    private String category;
    private Boolean checkedOut;

    public Equipment(int id, String itemName, String category, Boolean checkedOut) {
        this.id = id;
        this.itemName = itemName;
        this.category = category;
        this.checkedOut = checkedOut;
    }

    public int getId() {
        return id;
    }

    public String getItemName() {
        return itemName;
    }

    public String getCategory() {
        return category;
    }

    public Boolean isAvailable() {
        return checkedOut;
    }
}
