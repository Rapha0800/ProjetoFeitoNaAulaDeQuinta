package br.com.carstore.carstore.dto;

import java.util.List;

public class CarResponseBody {

    private List<carDTO> cars;

    public CarResponseBody(List<carDTO> cars) {
        this.cars = cars;
    }

    public List<carDTO> getCars() {
        return cars;
    }

}
