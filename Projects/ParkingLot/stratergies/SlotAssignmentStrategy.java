package Projects.ParkingLot.stratergies;

import Projects.ParkingLot.models.Gate;
import Projects.ParkingLot.models.ParkingSlot;
import Projects.ParkingLot.models.VehicleTypes;

public interface SlotAssignmentStrategy {
    public ParkingSlot getSlot(Gate gate, VehicleTypes vehicleType);
}
