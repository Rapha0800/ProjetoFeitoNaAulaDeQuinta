package br.com.carstore.carstore.service;


import br.com.carstore.carstore.dto.carDTO;

import java.util.List;

public interface CarService {

    List<carDTO> findAll();

    void save(carDTO carDTO);

    void deleteById(String id);

    void update(String id, carDTO carDTO);
}
