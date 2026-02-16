package interceptors;

import io.grpc.*;

public class ApiKeyInterceptor implements ServerInterceptor {

  @Override
  public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
      ServerCall<ReqT, RespT> serverCall,
      Metadata metadata, ServerCallHandler<ReqT, RespT> serverCallHandler
  ) {
    String key= metadata.get(Metadata.Key.of("api-key", Metadata.ASCII_STRING_MARSHALLER));
    if(key!=null && key.equals("123456")){
      return serverCallHandler.startCall(serverCall, metadata);
    } else {
       serverCall.close(Status.UNAUTHENTICATED,metadata);
    }
    return new ServerCall.Listener<ReqT>() {

    };
  }
}
