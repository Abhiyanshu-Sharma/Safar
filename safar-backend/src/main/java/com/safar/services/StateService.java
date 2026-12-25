package com.safar.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.safar.entities.State;
import com.safar.repositories.StateRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StateService {

    private final StateRepository stateRepository;

    public List<State> getAllStates() {
        return stateRepository.findAll();
    }

    public State createState(State state) {
        String trimmedName = state.getName().trim();
        if (stateRepository.existsByNameIgnoreCase(trimmedName)) {
            throw new IllegalArgumentException("State already exists: " + trimmedName);
        }
        state.setName(trimmedName);
        return stateRepository.save(state);
    }

    public void deleteState(Integer stateId) {
        if (!stateRepository.existsById(stateId)) {
            throw new IllegalArgumentException("State not found with id: " + stateId);
        }
        stateRepository.deleteById(stateId);
    }
}