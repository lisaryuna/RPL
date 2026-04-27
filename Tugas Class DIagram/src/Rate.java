public class Rate {
    private int rateId;
    private String vehicleType;
    private int baseRate;
    private Admin lastUpdatedBy;

    public Rate(int rateId, String vehicleType, int baseRate, Admin lastUpdatedBy) {
        this.rateId = rateId;
        this.vehicleType = vehicleType;
        this.baseRate = baseRate;
        this.lastUpdatedBy = lastUpdatedBy;
    }

    public int getBaseRate() {
        return baseRate;
    }

    public String getVehicleType() {
        return vehicleType;
    }
}
