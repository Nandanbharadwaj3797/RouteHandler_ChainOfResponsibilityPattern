package services;

import DTO.Request;

public interface TokenService {
    boolean validateToken(Request request);
}
