package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import service.HealthService;

import java.io.IOException;
import java.util.Map;

public class HealthController implements HttpHandler {
    private final HealthService service;

    public HealthController(HealthService service) {
        this.service = service;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        //1 http://localhost:8080/health?name=lucie ==> reponse ok lucie
        //2 http://localhost:8080/health ==> reponse ok
        //3 http://localhost:8080/health?color=red ==> reponse erreur 400 filtre inconnu

        String query = exchange.getRequestURI().getQuery();
        // 1 query = "name=lucie"
        // 2 query = null
        // 3 query = "color=red"

        if(query == null) {
            Json.send(exchange, 200, Map.of("status", "ok"));
            return;
        }
        String name = UtilsController.readName(query);
        // 1 name = lucie
        // 3 name = null
        if(name == null) {
            Json.send(exchange, 400, Map.of("status", "Filtre inconnu : " + query));
            return;
        }

        Json.send(exchange, 200, Map.of("status", service.status(name)));
    }
}
