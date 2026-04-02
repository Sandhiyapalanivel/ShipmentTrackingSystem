

import com.organization.Expection.ShipmentNotFoundException;
import com.organization.Service.ShipmentService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ShipmentService service = new ShipmentService();

        while (true) {

            System.out.println("\n===== Courier Tracking System =====");
            System.out.println("1. Track Shipment");
            System.out.println("2. Update Shipment");
            System.out.println("3. View Tracking History");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Tracking ID: ");
                        String id = sc.nextLine();
                        service.trackShipment(id);
                        break;

                    case 2:
                        System.out.print("Enter Tracking ID: ");
                        String updateId = sc.nextLine();
                        service.updateShipment(updateId);
                        break;

                    case 3:
                        System.out.print("Enter Tracking ID: ");
                        String historyId = sc.nextLine();
                        service.viewHistory(historyId);
                        break;

                    case 4:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (ShipmentNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}