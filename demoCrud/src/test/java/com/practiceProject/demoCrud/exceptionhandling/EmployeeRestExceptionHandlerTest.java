package com.practiceProject.demoCrud.exceptionhandling;

import com.practiceProject.demoCrud.exceptionhandling.EmployeeErrorResponse;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeRestExceptionHandlerTest {

    private final EmployeeRestExceptionHandler handler = new EmployeeRestExceptionHandler();

    @Test
    void handleEmployeeNotFoundExceptionReturnsNotFound() {
        EmployeeNotFoundException ex = new EmployeeNotFoundException("Not found");
        ResponseEntity<EmployeeErrorResponse> response = handler.handleException(ex);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Not found", response.getBody().getMessage());
    }

    @Test
    void handleGenericExceptionReturnsBadRequest() {
        Exception ex = new Exception("Bad input");
        ResponseEntity<EmployeeErrorResponse> response = handler.handleException(ex);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Bad input", response.getBody().getMessage());
    }
}
