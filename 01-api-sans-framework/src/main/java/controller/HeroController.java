package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import service.HeroService;

import java.io.IOException;
import java.util.Map;

public class HeroController implements HttpHandler {
    private final HeroService service;

    public HeroController(HeroService service) {
        this.service = service;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        // 1 /heroes            => 200, tous les héros
        // 2 /heroes?name=merl  => 200, les héros dont le nom contient 'merl'
        // 3 /heroes?color=red  => 400, filtre inconnu

        String query = exchange.getRequestURI().getQuery();

        // Cas 1 : pas de filtre
        if (query == null) {
            Json.send(exchange, 200, service.findAll());
            return;
        }

        // Cas 3 : un filtre inconnu
        String name = UtilsController.readName(query);
        if (name == null) {
            Json.send(exchange, 400, Map.of("error", "Filtre inconnu : " + query));
            return;
        }

        // Cas 2 : le filtre par nom
        Json.send(exchange, 200, service.findByName(name));
    }
}
