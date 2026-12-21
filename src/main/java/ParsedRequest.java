public class ParsedRequest {
    private byte[] messageSize = new byte[8];
    private byte[] requestApiKey = new byte[2];
    private byte[] requestApiVersion = new byte[2];
    private byte[] correlationId = new byte[4];
    private byte[] clientId;
    private byte[] taggedFields;

    public ParsedRequest() {
    }

    public ParsedRequest(byte[] messageSize, byte[] requestApiKey, byte[] requestApiVersion, byte[] correlationId, byte[] clientId, byte[] taggedFields) {
        this.messageSize = messageSize;
        this.requestApiKey = requestApiKey;
        this.requestApiVersion = requestApiVersion;
        this.correlationId = correlationId;
        this.clientId = clientId;
        this.taggedFields = taggedFields;
    }

    public byte[] getMessageSize() {
        return messageSize;
    }

    public void setMessageSize(byte[] messageSize) {
        this.messageSize = messageSize;
    }

    public byte[] getRequestApiKey() {
        return requestApiKey;
    }

    public void setRequestApiKey(byte[] requestApiKey) {
        this.requestApiKey = requestApiKey;
    }

    public byte[] getRequestApiVersion() {
        return requestApiVersion;
    }

    public void setRequestApiVersion(byte[] requestApiVersion) {
        this.requestApiVersion = requestApiVersion;
    }

    public byte[] getCorrelationId() {
        return correlationId;
    }

    public void setCorrelationId(byte[] correlationId) {
        this.correlationId = correlationId;
    }

    public byte[] getClientId() {
        return clientId;
    }

    public void setClientId(byte[] clientId) {
        this.clientId = clientId;
    }

    public byte[] getTaggedFields() {
        return taggedFields;
    }

    public void setTaggedFields(byte[] taggedFields) {
        this.taggedFields = taggedFields;
    }
}
