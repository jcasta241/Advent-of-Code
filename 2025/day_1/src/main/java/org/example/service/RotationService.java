package org.example.service;

import org.example.model.Direction;
import org.example.model.Rotation;
import org.springframework.stereotype.Service;

@Service
public class RotationService {

    private static final int MAX_STATE = 100;

    public int rotate(int currentState, Rotation rotation) {
        int multiplier = rotation.getDirection() == Direction.LEFT ? -1 : 1;
        int newState = currentState + (multiplier * rotation.getDistance());

        if (newState < 0) {
            newState = MAX_STATE + newState;
        }

        return newState % MAX_STATE;
    }
}


