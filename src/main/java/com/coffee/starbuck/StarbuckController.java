package com.coffee.starbuck;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/starbuck")
public class StarbuckController {

    private final StarbuckService starbuckService;

    public StarbuckController(StarbuckService starbuckService) {
        this.starbuckService = starbuckService;
    }

    @GetMapping
    public List<Starbuck> getStarbuck(){
        return starbuckService.getAllStarbuck();
    }

    @PostMapping
    public void addNewStarbuck(@RequestBody Starbuck starbuck){
        starbuckService.insertStarbuck(starbuck);
    }

    @GetMapping("{id}")
    public Starbuck getStarbuckById(@PathVariable Integer id){
        return starbuckService.getStarbuckById(id);
    }
}
