package Projects.ParkingLot.repositories;

import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

import Projects.ParkingLot.models.Gate;

public class GateRepository {
    private Map<Long, Gate> gates = new TreeMap<>();

    public Optional<Gate> findGateById(Long gateId) {
        // db.execute();
        if (gates.containsKey(gateId)) {
            return Optional.of(gates.get(gateId));
        }
        return Optional.empty();
    }
}
