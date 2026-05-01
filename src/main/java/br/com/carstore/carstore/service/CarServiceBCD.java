package br.com.carstore.carstore.service;

import br.com.carstore.carstore.dao.CarDao;
import br.com.carstore.carstore.dto.carDTO;

import java.util.List;
import java.util.UUID;

public class CarServiceBCD implements CarService{

    private final CarDao carDao;


    public CarServiceBCD(CarDao carDao) {
        this.carDao = carDao;
    }

    @Override
    public List<carDTO> findAll() {

        return carDao.findAll();

    }

    @Override
    public void save(carDTO carDTO) {

        if (carDTO.getId() == null) {
            UUID uuid = UUID.randomUUID();
            carDTO.setId(uuid.toString());
        }

        carDao.save(carDTO);

    }

    @Override
    public void deleteById(String id) {

        carDao.deleteById(id);

    }

    @Override
    public void update(String id, carDTO carDTO) {

        carDao.update(id, carDTO);

    }

    // @Override
    // public carDTO findById(String id) {
    //
    //      return carDao.findById(id);
    // }
}
