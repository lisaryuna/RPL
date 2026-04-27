import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("PARKING SYSTEM SIMULATION STARTED");

        Admin admin1 = new Admin(101, "admin1@parkir.com", "12345", "Admin Rakha", "Active");
        admin1.displayRole();

        Rate motorcycleRate = new Rate(1, "Motorcycle", 3000, admin1);
        Rate carRate = new Rate(2, "Car", 5000, admin1);

        ParkingSlot slotA01 = new ParkingSlot(1, "A-01", "Empty");
        ParkingSlot slotA02 = new ParkingSlot(2, "A-01", "Empty");

        System.out.println();
        System.out.println("SIMULATION 1: Vehicle Entry & Exit");
        LocalDateTime entry1 = LocalDateTime.of(2026,4, 21, 8, 0);
        ParkingTransaction trx1 = new ParkingTransaction("TRX-001", "DA 1234 AB", carRate, slotA01, entry1);

        LocalDateTime exit1 = LocalDateTime.of(2026, 4, 21, 10, 0);
        trx1.recordExit(exit1);
        trx1.processPayment();
        trx1.printReceipt();

        System.out.println();
        System.out.println("SIMULATION 2: Vehicle Entry, Not Yet Exited");
        LocalDateTime entry2 = LocalDateTime.of(2026, 4, 21, 10, 45);
        ParkingTransaction trx2 = new ParkingTransaction("TRX-002", "DA 5678 CD", motorcycleRate, slotA02, entry2);
        trx2.printReceipt();
    }
}
