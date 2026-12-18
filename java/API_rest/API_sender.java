import java.net.Socket;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;

public class API_sender {
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(new FileInputStream("dados.txt", StandardCharsets.UTF_8)));
        bufferedWriter out = new BufferedWriter(new OutputStream(new FileOutputStream("dados.txt")));

        Bytes[] JSONbytes = in.read();
        String JSONString = new String(JSONbytes);

        Socket server = new Socket("localhost", 8080);

        BufferedReader in_socket = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        bufferedWriter out_socket = new BufferedWriter(new OutputStream(socket.getOutputStream()));

        StringBuilder request = new StringBuilder();
        request.append("POST ").append("/API_rest/dados.txt").append(" HTTP/1.1\r\n");
        request.append("Host: ").append("localhost").append("\r\n");
        request.append("Content-Type: application/json; charset=UTF-8\r\n");
        request.append("Content-Length: ").append(JSONbytes.length).append("\r\n");
        request.append("Connection: close\r\n");
        request.append("\r\n");

        out.write(request.toString().getBytes(StandardCharsets.UTF_8));
        out.write(jsonBytes);

    }
}