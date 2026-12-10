package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import service.RoleService;

import java.io.IOException;

public class RoleController implements HttpHandler {
    private final RoleService service;

    public RoleController(RoleService service) {
        this.service = service;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        Json.send(exchange, 200, service.getRoles());
    }
}
