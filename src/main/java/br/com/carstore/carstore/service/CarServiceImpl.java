package br.com.carstore.carstore.service;

import br.com.carstore.carstore.dto.carDTO;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Service
public class CarServiceImpl implements CarService{

    private final List<carDTO> carList;

    public CarServiceImpl() {
        this.carList = new ArrayList<>();
    }

    public List<carDTO> findAll() {
        return this.carList;
    }

    public void save(carDTO carDTO) {
        if (carDTO.getId() == null) {
            carDTO.setId(UUID.randomUUID().toString());
        }
        this.carList.add(carDTO);
    }

    public void deleteById(String id) {
        this.carList.removeIf(car -> car.getId().equals(id));
    }

    public void update(String id, carDTO carDTO) {

        carDTO.setId(id);

        this.carList.replaceAll(car -> car.getId().equals(id) ? carDTO : car);
    }



}
