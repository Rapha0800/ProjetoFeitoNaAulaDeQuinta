package br.com.carstore.carstore.Controller;

import br.com.carstore.carstore.dto.carDTO;
import br.com.carstore.carstore.service.CarServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class HomeController {

    private final CarServiceImpl service;

    public HomeController(CarServiceImpl service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("carDTO", new carDTO());
        return "index";
    }

    @PostMapping("/cars")
    public String createCar(carDTO carDTO, BindingResult result) {
        service.save(carDTO);
        return "redirect:/cars";
    }

    @GetMapping("/cars")
    public String getCars(Model model) {
        List<carDTO> allCars = service.findAll();
        model.addAttribute("cars", allCars);
        return "dashboard";
    }
}
