package Projects.ParkingLot;

import Projects.ParkingLot.controllers.TokenController;
import Projects.ParkingLot.dtos.IssueTokenRequestDTO;
import Projects.ParkingLot.dtos.IssueTokenResponseDTO;
import Projects.ParkingLot.models.VehicleTypes;
import Projects.ParkingLot.repositories.GateRepository;
import Projects.ParkingLot.repositories.ParkingLotRepository;
import Projects.ParkingLot.repositories.TokenRepository;
import Projects.ParkingLot.repositories.VehicleRepository;
import Projects.ParkingLot.services.TokenService;

public class Client {
    public static void main(String[] args) {
        // Contollers -> services -> repo

        ParkingLotRepository parkingLotRepository = new ParkingLotRepository();
        TokenRepository tokenRepository = new TokenRepository();
        GateRepository gateRepository = new GateRepository();
        VehicleRepository vehicleRepository = new VehicleRepository();

        TokenService tokenService = new TokenService(
            gateRepository,
            vehicleRepository,
            parkingLotRepository,
            tokenRepository
        );

        TokenController tokenController = new  TokenController(tokenService);

        IssueTokenRequestDTO issueTokenRequestDTO = new IssueTokenRequestDTO();
        issueTokenRequestDTO.setGateId(1L);
        issueTokenRequestDTO.setVehicleNumber("DL1234");
        issueTokenRequestDTO.setVehicleOwnerName("Suresh");
        issueTokenRequestDTO.setVehicleTypes(VehicleTypes.CAR);

        IssueTokenResponseDTO issueTokenResponseDTO = tokenController.issueToken(issueTokenRequestDTO);
    }
}
