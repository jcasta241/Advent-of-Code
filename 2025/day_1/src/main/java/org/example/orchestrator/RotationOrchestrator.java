package org.example.orchestrator;


import lombok.RequiredArgsConstructor;
import org.example.model.Direction;
import org.example.model.Rotation;
import org.example.service.RotationService;
import org.springframework.stereotype.Component;

import java.io.*;
import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
public class RotationOrchestrator {

    private static final String INPUT_FILE = "input.txt";
    private static final int STARTING_STATE = 50;
    private static final int HIT_STATE = 0;

    private final RotationService rotationService;

    public void run() throws IOException {
        InputStream inputStream = RotationOrchestrator.class.getClassLoader().getResourceAsStream(INPUT_FILE);

        if (inputStream == null) {
            throw new FileNotFoundException("input.txt not found in resources");
        }

        int currentState = STARTING_STATE;
        int totalHits = 0;

        try (BufferedReader bufferedReader = new BufferedReader(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8)
        )) {
            String line;

            while ((line = bufferedReader.readLine()) != null) {
                currentState = rotationService.rotate(currentState, extractRotation(line));
                totalHits += (currentState == HIT_STATE ? 1 : 0);
            }
        }

        System.out.println("Total hits: " + totalHits);
    }

    public Direction parseDirection(char direction) {
        if (direction == 'L') {
            return Direction.LEFT;
        } else if (direction == 'R') {
            return Direction.RIGHT;
        } else {
            throw new IllegalArgumentException("Invalid direction: " + direction);
        }
    }

    public int parseDistance(String distance) {
        try {
            return Integer.parseInt(distance);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid distance in line: " + distance, e);
        }
    }

    public Rotation extractRotation(String line) {
        if (line == null || line.length() < 2) {
            throw new IllegalArgumentException("Line cannot be null, empty and must contain direction and distance");
        }

        return new Rotation(
                parseDirection(line.charAt(0)),
                parseDistance(line.substring(1))
        );
    }
}
