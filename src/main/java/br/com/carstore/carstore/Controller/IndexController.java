package br.com.carstore.carstore.Controller;


import br.com.carstore.carstore.dto.carDTO;
import br.com.carstore.carstore.service.CarService;
import org.springframework.http.ResponseEntity;
import br.com.carstore.carstore.dto.CarResponseBody;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class IndexController {

    private final CarService carService;

    public IndexController(CarService service) {
        this.carService = service;
    }

    @GetMapping("/api/cars")
    public ResponseEntity<CarResponseBody> home() {
        List<carDTO> allCars = carService.findAll();
        CarResponseBody carResponseBody = new CarResponseBody(allCars);
        return ResponseEntity.ok(carResponseBody);
    }

    @PostMapping("/api/cars")
    public ResponseEntity<carDTO> createCar(@RequestBody carDTO car) {
        this.carService.save(car);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/api/cars/{id}")
    public ResponseEntity<carDTO> deleteCar(@PathVariable String id) {
        this.carService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/api/cars/{id}")
    public ResponseEntity<carDTO> updateCar(@PathVariable String id, @RequestBody carDTO carDTO) {
        this.carService.update(id, carDTO);
        return ResponseEntity.ok(carDTO);
    }

}
