package com.udea.droolrules.service;

import com.udea.droolrules.model.FlightRequest;
import com.udea.droolrules.model.FlightResponse;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FlightEvaluationService {

    @Autowired
    private KieContainer kieContainer;

    public FlightResponse evaluateFlight(FlightRequest request) {
        FlightResponse response = new FlightResponse();
        KieSession kieSession = kieContainer.newKieSession();
        try {
            // Insertar los hechos (request, passenger y response)
            kieSession.insert(request);
            if (request.getPassenger() != null) {
                kieSession.insert(request.getPassenger());
            }
            kieSession.insert(response);

            // Ejecutar todas las reglas
            int rulesFired = kieSession.fireAllRules();
            System.out.println("🔥 Reglas ejecutadas: " + rulesFired);
        } finally {
            kieSession.dispose();
        }

        return response;
    }
}
