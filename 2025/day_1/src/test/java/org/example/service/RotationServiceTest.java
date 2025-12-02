package org.example.service;

import org.example.model.Direction;
import org.example.model.Rotation;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(properties = "run.orchestrator=false")
class RotationServiceTest {

    @Autowired
    private RotationService rotationService;

    @Test
    void testRotateLeft() {

        int currentState = 50;
        Rotation rotation = new Rotation(Direction.LEFT, 68);

        int actual = rotationService.rotate(currentState, rotation);
        int expected = 82;

        assertEquals(expected, actual);
    }

    @Test
    void testRotateRight() {
        int currentState = 52;
        Rotation rotation = new Rotation(Direction.RIGHT, 48);

        int actual = rotationService.rotate(currentState, rotation);
        int expected = 0;

        assertEquals(expected, actual);
    }

    @Test
    void testRotateZeroDistance() {
        int currentState = 50;
        Rotation rotation = new Rotation(Direction.LEFT, 0);

        int actual = rotationService.rotate(currentState, rotation);
        int expected = 50;

        assertEquals(expected, actual);
    }
}