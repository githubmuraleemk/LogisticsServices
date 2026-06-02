package com.logistics.parcel.util;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class TrackingNumberGenerator {

    private final JdbcTemplate jdbcTemplate;

    // ✅ Constructor Injection (MANDATORY without Lombok)
    public TrackingNumberGenerator(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String generate(String regionCode) {
        jdbcTemplate.execute("CALL generate_tracking_number('" + regionCode + "', @trackingNo)");
        return jdbcTemplate.queryForObject("SELECT @trackingNo", String.class);
    }
}
