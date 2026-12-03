package Projects.ParkingLot.services;

import java.util.Date;
import java.util.Optional;

import Projects.ParkingLot.models.Gate;
import Projects.ParkingLot.models.ParkingSlot;
import Projects.ParkingLot.models.ParkingSlotStatus;
import Projects.ParkingLot.models.SlotAssignmentStrategyType;
import Projects.ParkingLot.models.Token;
import Projects.ParkingLot.models.Vehicle;
import Projects.ParkingLot.models.VehicleTypes;
import Projects.ParkingLot.repositories.GateRepository;
import Projects.ParkingLot.repositories.ParkingLotRepository;
import Projects.ParkingLot.repositories.TokenRepository;
import Projects.ParkingLot.repositories.VehicleRepository;
import Projects.ParkingLot.stratergies.SlotAssignmentStrategyFactory;

// DTO: Client -> Controller

public class TokenService {
    private GateRepository gateRepository;
    private VehicleRepository vehicleRepository;
    private ParkingLotRepository parkingLotRepository;
    private TokenRepository tokenRepository;
    
    public TokenService(
        GateRepository gateRepository,
        VehicleRepository vehicleRepository,
        ParkingLotRepository parkingLotRepository,
        TokenRepository tokenRepository
    ) {
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.parkingLotRepository = parkingLotRepository;
        this.tokenRepository = tokenRepository;
    }

    public Token issueToken(
        String vehicleNumber,
        String vehicleOwnerName,
        Long gateId,
        VehicleTypes vehicleType
    ) {
        // 1. Create a token object
        Token token = new Token();
        token.setEntryTime(new Date());
        
        Optional<Gate> gateOptional = gateRepository.findGateById(gateId);
        if (gateOptional.isEmpty()) {
            throw new RuntimeException();
        }
        Gate gate = gateOptional.get();
        token.setGeneratedAt(gate);
        token.setGeneratedBy(gate.getCurrentOperator());

        Optional<Vehicle> optionalVehicle = vehicleRepository.getVehicleByNumber(vehicleNumber);
        Vehicle savedVehicle; 
        if (optionalVehicle.isEmpty()) {
            Vehicle newVechile = new Vehicle();
            newVechile.setVehicleNumber(vehicleNumber);
            newVechile.setOwnerName(vehicleOwnerName);
            newVechile.setVehicleType(vehicleType);
            savedVehicle = vehicleRepository.saveVehicle(newVechile);
        } else {
            savedVehicle = optionalVehicle.get();
        }

        token.setVehicle(savedVehicle);

        // 2. Assign a spot
        SlotAssignmentStrategyType slotAssignmentStrategyType = parkingLotRepository
            .findParkingLotByGate(gate)
            .getSlotAssignmentStrategy();

        ParkingSlot parkingSlot = SlotAssignmentStrategyFactory
            .getSlotAssignmentStrategy(slotAssignmentStrategyType)
            .getSlot(gate, vehicleType);

        token.setParkingSlot(parkingSlot);
        parkingSlot.setParkingSlotStatus(ParkingSlotStatus.FILLED);

        // 3. return token
        Token savedToken = tokenRepository.savToken(token);
        savedToken.setNumber("TICKET - " + savedToken.getId());
        return savedToken;
    }
}
