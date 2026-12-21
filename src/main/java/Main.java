import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Arrays;

public class Main {
    public static void main(String[] args){

        ServerSocket serverSocket = null;
        Socket clientSocket = null;
        int port = 9092;
        try {
            serverSocket = new ServerSocket(port);
            // Since the tester restarts your program quite often, setting SO_REUSEADDR
            // ensures that we don't run into 'Address already in use' errors
            serverSocket.setReuseAddress(true);
            // Wait for connection from client.
            clientSocket = serverSocket.accept();

            byte[] buffer = new byte[1024];
            InputStream inputStream = clientSocket.getInputStream();
            int bytesRead;

            while ((bytesRead = inputStream.read(buffer)) != -1) {
                byte[] request =  Arrays.copyOf(buffer, bytesRead);
                ParsedRequest parsedRequest = RequestManager.parseRawRequest(request);

                KafkaMessage kafkaMessage = new KafkaMessage();
                Header header = new Header();
                header.setCorrelationId(parsedRequest.getCorrelationId());

                kafkaMessage.setHeader(header);
                kafkaMessage.setMessageSize(parsedRequest.getMessageSize());
                clientSocket.getOutputStream().write(kafkaMessage.toBytes());
            }

        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        } finally {
            try {
                if (clientSocket != null) {
                    clientSocket.close();
                }
            } catch (IOException e) {
                System.out.println("IOException: " + e.getMessage());
            }
        }
    }
}
