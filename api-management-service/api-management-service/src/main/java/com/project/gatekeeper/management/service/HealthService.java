package com.project.gatekeeper.management.service;

import com.project.gatekeeper.management.responseDto.HealthResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HealthService {

    //here we have checked both database connection status and api health status and return the response accordingly
//we have checked the database connection status by executing a simple query "SELECT 1" and if it returns 1 then we can say that the database is up and running otherwise it is down

    public final JdbcTemplate jdbcTemplate;

    public String getHealth() {
        String dbStatus = "Down";
        try {

            //queryforobject is used to execute a query that returns a single row with a single column.
            // In this case, we are executing the query "SELECT 1" which returns a single row with a single column containing the value 1.
            // If the query executes successfully and returns the value 1, we can say that the database is up and running.

            Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);

            if (Integer.valueOf(1).equals(result)) {
                dbStatus = "Up";
            }
        }
        catch (Exception e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }

        return dbStatus;
    }
}
