public class DeserializedRequest {
    private int messageSize;
    private int requestApiKey;
    private int requestApiVersion;
    private int correlationId;
    private String clientId;
    private byte[] taggedFields = {0x00};

    public DeserializedRequest() {
    }

    public DeserializedRequest(int messageSize, int requestApiKey, int requestApiVersion, int correlationId, String clientId, byte[] taggedFields) {
        this.messageSize = messageSize;
        this.requestApiKey = requestApiKey;
        this.requestApiVersion = requestApiVersion;
        this.correlationId = correlationId;
        this.clientId = clientId;
        this.taggedFields = taggedFields;
    }

    public int getMessageSize() {
        return messageSize;
    }

    public void setMessageSize(int messageSize) {
        this.messageSize = messageSize;
    }

    public int getRequestApiKey() {
        return requestApiKey;
    }

    public void setRequestApiKey(int requestApiKey) {
        this.requestApiKey = requestApiKey;
    }

    public int getRequestApiVersion() {
        return requestApiVersion;
    }

    public void setRequestApiVersion(int requestApiVersion) {
        this.requestApiVersion = requestApiVersion;
    }

    public int getCorrelationId() {
        return correlationId;
    }

    public void setCorrelationId(int correlationId) {
        this.correlationId = correlationId;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public byte[] getTaggedFields() {
        return taggedFields;
    }

    public void setTaggedFields(byte[] taggedFields) {
        this.taggedFields = taggedFields;
    }
}
