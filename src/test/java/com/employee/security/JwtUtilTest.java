package com.employee.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.assertj.core.api.Assertions.assertThat;

class JwtUtilTest {

    private JwtUtil jwtUtil;

    @BeforeEach
    void setup() {
        jwtUtil = new JwtUtil();

        // inject values manually
        ReflectionTestUtils.setField(jwtUtil, "secret",
        	    "thisIsAVeryLongSecretKeyForJwtHS512AlgorithmAndMustBeAtLeast64BytesLong!!");
        ReflectionTestUtils.setField(jwtUtil, "expirationMs", 3600000L);
    }

    @Test
    void generateAndValidateToken() {
        String token = jwtUtil.generateToken("user");

        assertThat(token).isNotNull();
        assertThat(jwtUtil.validateToken(token)).isTrue();
        assertThat(jwtUtil.extractUsername(token)).isEqualTo("user");
    }
}