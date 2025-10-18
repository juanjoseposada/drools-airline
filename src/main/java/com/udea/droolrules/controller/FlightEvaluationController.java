package com.udea.droolrules.controller;

import com.udea.droolrules.model.FlightRequest;
import com.udea.droolrules.model.FlightResponse;
import com.udea.droolrules.model.Passenger;
import com.udea.droolrules.service.FlightEvaluationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FlightEvaluationController {

    @Autowired
    private FlightEvaluationService flightEvaluationService;

    @GetMapping("/flight/form")
    public String showForm(Model model) {
        FlightRequest request = new FlightRequest();
        request.setPassenger(new Passenger());
        model.addAttribute("flightRequest", request);
        return "flightform";
    }

    @GetMapping("/")
    public String redirectToForm() {
        return "redirect:/flight/form";
    }

    @PostMapping("/flight/evaluate")
    public String evaluateFlight(@ModelAttribute FlightRequest flightRequest, Model model) {
        // Lógica de negocio delegada al servicio
        FlightResponse response = flightEvaluationService.evaluateFlight(flightRequest);

        // Mostrar resultados
        model.addAttribute("flightResponse", response);
        return "flightresult";
    }
}
