import java.nio.ByteBuffer;

public class KafkaMessage {

    private byte[] messageSize = new byte[32];
    private Header header;
    private String body;

    public KafkaMessage() {
    }

    public KafkaMessage(byte[] messageSize, Header header, String body) {
        this.messageSize = messageSize;
        this.header = header;
        this.body = body;
    }

    public byte[] toBytes() {
        return ByteBuffer.allocate(8)
                .put(messageSize)
                .put(header.getCorrelationId())
                .array();
    }

    public byte[] getMessageSize() {
        return messageSize;
    }

    public void setMessageSize(byte[] messageSize) {
        this.messageSize = messageSize;
    }

    public Header getHeader() {
        return header;
    }

    public void setHeader(Header header) {
        this.header = header;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }
}
