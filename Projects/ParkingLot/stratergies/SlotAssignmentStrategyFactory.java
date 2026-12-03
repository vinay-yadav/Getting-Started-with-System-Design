package Projects.ParkingLot.stratergies;

import Projects.ParkingLot.models.SlotAssignmentStrategyType;

public class SlotAssignmentStrategyFactory {
    public static SlotAssignmentStrategy getSlotAssignmentStrategy(SlotAssignmentStrategyType slotAssignmentStrategyType) {
        return new RandomSlotAssignmentStrategy();
    }
}
