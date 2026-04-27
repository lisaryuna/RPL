import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ParkingTransaction implements TransactionOperation {
    private String transactionId;
    private String licensePlate;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private int totalCost;
    private String paymentStatus;

    private Rate rate;
    private ParkingSlot slot;

    public ParkingTransaction(String transactionId, String licensePlate, Rate rate, ParkingSlot slot, LocalDateTime entryTime) {
        this.transactionId = transactionId;
        this.licensePlate = licensePlate;
        this.rate = rate;
        this.slot = slot;
        this.entryTime = entryTime;
        this.paymentStatus = "Pending";
        this.slot.updateStatus("Occupied");
    }

    public void recordExit(LocalDateTime exitTime) {
        this.exitTime = exitTime;
        this.totalCost = calculateTotalCost();
        this.slot.updateStatus("Empty");
    }

    @Override
    public int calculateTotalCost() {
        if (exitTime == null) return 0;
        long parkirHours = Duration.between(entryTime, exitTime).toHours();
        if (parkirHours == 0) parkirHours = 1;
        return (int) (parkirHours * rate.getBaseRate());
    }

    @Override
    public void processPayment() {
        this.paymentStatus = "Paid";
        System.out.println("Payment successful for Plate " + licensePlate + ", Amount: Rp" + totalCost);
    }

    public void printReceipt() {
        System.out.println("TRANSACTION RECEIPT " + transactionId);
        System.out.println("License Plate: " + licensePlate + " (" + rate.getVehicleType() + ")");
        System.out.println("Parking Block: " + slot.getBlockName() + " | Current Slot Status: " + slot.getSlotStatus());
        System.out.println("Payment Status: " + paymentStatus + (paymentStatus.equals("Pending") ? "(Rp" + totalCost + ")" : ""));
    }
}
