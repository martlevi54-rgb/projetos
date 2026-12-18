package API_rest;

import java.util.Map;
import java.util.HashMap;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;
import java.net.ServerSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

public class API {
    public static void main(String[] args) throws Exception {

        Map<String, String> headers = new HashMap<>();

        ServerSocket server = new ServerSocket(8080, 1, InetAddres.getLoopbackAddress());
        Socket client = server.accept;

        System.out.println("HostAddress=" + client.getInetaddress().getHostAddress());
        System.out.println("HostName=" + client.getInetAddress().getHostName());
        System.out.println("Port=" + client.getInetAddress().getPort());

        BufferedReader reader = new BufferedReader(new InputStreamReader(client.getInputStream(), StandardCharsets.UTF_8);
        OutputStream out = client.getOutputStream();

        String requestline = reader.readLine();
        String method = Requestline.trim().split(" ")[0];
        String path = requestline.trim().split(" "))[1];
        String version = requestline.trim().split(" ")[2];

        System.out.println("");

        String line;
        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            headers.put(line.split(":")[0], line.split(":")[1]);
        }
        for (Map.entry<String, String> entry : headers.entrySet()) {
            if (entry.getKey().toLowerCase().trim().startsWith("content-length")) {
                int content_length = Integer.parseInt(entry.getValue());
                if (content_length > 0) {
                    char[] buffer = new char[content_length];
                    reader.read(buffer, 0, buffer.length);
                    String JSONreceived = new String(buffer);
                    System.out.println("\nArquivo JSON: " + JSONreceived + "\n");
                }
            }
        }
        String JSONresponse = "{\"status\": \"sucesso\", \"mensagem\": \"Dados recebidos via Socket!\"}";
        Bytes[] JSONreponse_in_bytes = JSONresponse.getBytes(StandardCharsets.UTF_8);
        String httpResponse =
                "HTTP/1.1 200 OK\r\n" +
                        "Content-Type: application/json; charset=UTF-8\r\n" +
                        "Content-Length: " + jsonByteResponse.length + "\r\n" +
                        "Connection: close\r\n" +
                        "\r\n";

        out.write(httpResponse.getBytes(StandardCharsets.UTF_8));
        out.write(jsonByteResponse);
        client.close();
    }
}