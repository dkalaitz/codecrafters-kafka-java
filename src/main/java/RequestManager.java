import java.nio.ByteBuffer;
import java.util.Arrays;

public class RequestManager {

    public static ParsedRequest parseRawRequest(byte[] request) {
        ParsedRequest parsedRequest = new ParsedRequest();
        parsedRequest.setMessageSize(Arrays.copyOfRange(request, 0, 4));
        parsedRequest.setRequestApiKey(Arrays.copyOfRange(request, 4, 6));
        parsedRequest.setRequestApiVersion(Arrays.copyOfRange(request, 6, 8));
        parsedRequest.setCorrelationId(Arrays.copyOfRange(request,8, 12));
//        serializedRequest.setClientId(Arrays.copyOfRange(request, ));
//        serializedRequest.setRequestApiKey(Arrays.copyOfRange(request,));
        return parsedRequest;
    }

    public static DeserializedRequest deserializeRequest(byte[] request) {
        ByteBuffer buffer = ByteBuffer.wrap(request);
        DeserializedRequest deserializedRequest = new DeserializedRequest();
        deserializedRequest.setMessageSize(buffer.getInt());
        deserializedRequest.setRequestApiKey(buffer.getShort());
        deserializedRequest.setRequestApiVersion(buffer.getShort());
        deserializedRequest.setCorrelationId(buffer.getInt());
        return deserializedRequest;
    }

}
