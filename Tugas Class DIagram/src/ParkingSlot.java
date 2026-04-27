public class ParkingSlot {
    private int slotId;
    private String blockName;
    private String slotStatus;

    public ParkingSlot(int slotId, String blockName, String slotStatus) {
        this.slotId = slotId;
        this.blockName = blockName;
        this.slotStatus = slotStatus;
    }

    public void updateStatus(String status) {
        this.slotStatus = status;
    }
    public String getBlockName() {
        return blockName;
    }
    public String getSlotStatus() {
        return slotStatus;
    }
}
