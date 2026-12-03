package Projects.ParkingLot.repositories;

import java.util.Map;
import java.util.TreeMap;

import Projects.ParkingLot.models.Gate;
import Projects.ParkingLot.models.ParkingLot;

public class ParkingLotRepository {
    private Map<Long, ParkingLot> parkingLots = new TreeMap<>();

    public ParkingLot findParkingLotByGate(Gate gate) {
        for (ParkingLot parkingLot: parkingLots.values()) {
            if (parkingLot.getGates().contains(gate)) {
                return parkingLot;
            }
        }

        return null;
    }
}
