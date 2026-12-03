package Projects.ParkingLot.controllers;

import Projects.ParkingLot.dtos.IssueTokenRequestDTO;
import Projects.ParkingLot.dtos.IssueTokenResponseDTO;
import Projects.ParkingLot.dtos.ResponseStatus;
import Projects.ParkingLot.models.Token;
import Projects.ParkingLot.services.TokenService;

// 1. Need to interact with the Client. 
// 2. When request comes, validations can hapend in controller

public class TokenController {
    private TokenService tokenService;

    public TokenController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    public IssueTokenResponseDTO issueToken(IssueTokenRequestDTO issueTokenRequestDTO) {
        IssueTokenResponseDTO response = new IssueTokenResponseDTO();

        try {
            Token token = tokenService.issueToken(
                issueTokenRequestDTO.getVehicleNumber(),
                issueTokenRequestDTO.getVehicleOwnerName(),
                issueTokenRequestDTO.getGateId(),
                issueTokenRequestDTO.getVehicleTypes()
            );

            response.setToken(token);
            response.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception ex) {
            response.setResponseStatus(ResponseStatus.FAILURE);
            response.setFailureMessage(ex.getMessage());
        }

        return response;
    }
}
