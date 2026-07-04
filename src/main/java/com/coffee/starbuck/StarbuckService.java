package com.coffee.starbuck;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StarbuckService {

    private StarbuckRepository starbuckRepository;

    public StarbuckService(StarbuckRepository starbuckRepository){
        this.starbuckRepository = starbuckRepository;
    }

    public List<Starbuck> getAllStarbuck(){
        return starbuckRepository.findAll();
    }

    public void insertStarbuck(Starbuck starbuck) {
        starbuckRepository.save(starbuck);
    }

    public Starbuck getStarbuckById(Integer id) {
        return starbuckRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(
                        id + " not found"
                ));
    }
}
