import com.sun.net.httpserver.HttpServer;
import controller.HealthController;
import controller.HeroController;
import controller.RoleController;
import repository.HeroRepository;
import repository.RoleRepository;
import service.HealthService;
import service.HeroService;
import service.RoleService;

import java.io.IOException;
import java.net.InetSocketAddress;

public class Main {
    static void main() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        HealthService healthService = new HealthService();
        HeroService heroService = new HeroService(new HeroRepository());
        RoleService roleService = new RoleService(new RoleRepository());
        server.createContext("/health", new HealthController(healthService));
        server.createContext("/heroes", new HeroController(heroService));
        server.createContext("/roles", new RoleController(roleService));
        server.start();
    }
}
