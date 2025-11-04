package  com.jwt;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Component
public class JwtUtils {
    private static final Logger logger= Logger.getLogger(JwtUtils.class);

    @Value("${hotel.app.jwtSecret}")
    private String jwtSecret;

    @Value("${hotel.app.jwtExpirationMs}")
    private int jwtExpirationMs;

}