public class SlotConverter {

    // Method to convert slot number into row and column
    public static void convertSlot(int slot) {

        int row = (slot - 1) / 3;
        int column = (slot - 1) % 3;

        System.out.println("Slot Number: " + slot);
        System.out.println("Row Index: " + row);
        System.out.println("Column Index: " + column);
    }

    public static void main(String[] args) {

        int slot = 5;

        convertSlot(slot);
    }
}
