public class Header {

    private byte[] correlationId = new byte[32];

    public Header() {}

    public Header(byte[] correlationId) {
        this.correlationId = correlationId;
    }

    public byte[] getCorrelationId() {
        return correlationId;
    }

    public void setCorrelationId(byte[] correlationId) {
        this.correlationId = correlationId;
    }
}
