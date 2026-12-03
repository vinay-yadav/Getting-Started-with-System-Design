package Projects.ParkingLot.dtos;

import Projects.ParkingLot.models.VehicleTypes;

public class IssueTokenRequestDTO {
    private String vehicleNumber;
    private String vehicleOwnerName;
    private Long gateId;
    private VehicleTypes vehicleTypes;

    public String getVehicleNumber() {
        return vehicleNumber;
    }
    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }
    public String getVehicleOwnerName() {
        return vehicleOwnerName;
    }
    public void setVehicleOwnerName(String vehicleOwnerName) {
        this.vehicleOwnerName = vehicleOwnerName;
    }
    public Long getGateId() {
        return gateId;
    }
    public void setGateId(Long gateId) {
        this.gateId = gateId;
    }
    public VehicleTypes getVehicleTypes() {
        return vehicleTypes;
    }
    public void setVehicleTypes(VehicleTypes vehicleTypes) {
        this.vehicleTypes = vehicleTypes;
    }
}
