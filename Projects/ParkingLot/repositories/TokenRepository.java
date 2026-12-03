package Projects.ParkingLot.repositories;

import java.util.Map;
import java.util.TreeMap;

import Projects.ParkingLot.models.Token;

public class TokenRepository {
    private Map<Long, Token> tokens = new TreeMap<>();
    private int previousId = 1;

    public Token savToken(Token token) {
        token.setId(previousId);
        tokens.put((long) previousId, token);
        previousId += 1;
        return token;
    }
}
