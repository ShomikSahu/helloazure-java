import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class HelloWorld {
    public static void main(String[] args) throws Exception {
        int port = 8080;

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/", exchange -> {
            String html = """
                    <!DOCTYPE html>
                    <html>
                    <head>
                        <title>Hello World - Azure</title>
                    </head>
                    <body>
                        <h1>Hello World!</h1>
                        <h2>Java Web Application on Microsoft Azure</h2>
                        <p>This application is running successfully using Azure Container Apps.</p>
                    </body>
                    </html>
                    """;

            byte[] response = html.getBytes(StandardCharsets.UTF_8);

            exchange.getResponseHeaders().set(
                    "Content-Type", "text/html; charset=UTF-8"
            );
            exchange.sendResponseHeaders(200, response.length);
            exchange.getResponseBody().write(response);
            exchange.close();
        });

        server.start();
        System.out.println("Hello World server running on port " + port);
    }
}