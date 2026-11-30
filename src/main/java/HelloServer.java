
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

public class HelloServer {

    public static void main(String[] args) throws Exception {

        int port = 8080;

        String greeting = System.getenv().getOrDefault("GREETING", "Bonjour");

        HttpServer server = HttpServer.create(
                new InetSocketAddress(port), 0);

        server.createContext("/", exchange -> {

            String host = InetAddress.getLocalHost().getHostName();

            String body = greeting
                    + " depuis la machine "
                    + host + " !\n";

            byte[] response = body.getBytes(StandardCharsets.UTF_8);

            exchange.getResponseHeaders().set(
                    "Content-Type", "text/plain; charset=UTF-8");

            exchange.sendResponseHeaders(200, response.length);

            try (var output = exchange.getResponseBody()) {
                output.write(response);
            }
        });

        server.start();

        System.out.println("Serveur demarre sur le port " + port);
    }
}

