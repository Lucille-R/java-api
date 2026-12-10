package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import service.HeroService;

import java.io.IOException;

public class HeroController implements HttpHandler {
    private final HeroService service;

    public HeroController(HeroService service) {
        this.service = service;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        Json.send(exchange, 200, service.getHeroes());
    }
}
