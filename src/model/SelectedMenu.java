package model;

public class SelectedMenu {
    Boolean valid;
    String message;
    String category;
    int index;

    public SelectedMenu(Boolean valid, String message, String category, int index) {
        this.valid = valid;
        this.message = message;
        this.category = category;
        this.index = index;
    }

    public String getMessage() {
        return message;
    }

    public Boolean isValid() {
        return valid;
    }


    public String getCategory() {
        return category;
    }

    public int getIndex() {
        return index;
    }


}
