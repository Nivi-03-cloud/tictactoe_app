import java.util.Scanner;

public class PlayerInput {

    // Method to read slot number
    public static int getSlotInput() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a slot number between 1 and 9: ");
        int slot = sc.nextInt();

        return slot;
    }

    public static void main(String[] args) {

        int selectedSlot = getSlotInput();

        System.out.println("You selected slot: " + selectedSlot);
    }
}
