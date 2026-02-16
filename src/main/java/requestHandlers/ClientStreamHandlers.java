package requestHandlers;

import io.grpc.stub.StreamObserver;
import models.practice.ClientStreamRequest;
import models.practice.ClientStreamResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.atomic.AtomicInteger;

public class ClientStreamHandlers
    implements StreamObserver<ClientStreamRequest> {

  private static final Logger log = LoggerFactory.getLogger(ClientStreamHandlers.class);
  private final AtomicInteger totalAmount = new AtomicInteger();
  private final StreamObserver<ClientStreamResponse> responseObserver;

  public ClientStreamHandlers(StreamObserver<ClientStreamResponse> responseObserver){
    this.responseObserver = responseObserver;
  }

  @Override
  public void onNext(ClientStreamRequest clientStreamRequest) {
    totalAmount.addAndGet(clientStreamRequest.getAmount());

  }

  @Override
  public void onError(Throwable throwable) {
  log.error("error in client stream",throwable);
  }

  @Override
  public void onCompleted() {
    responseObserver.onNext(ClientStreamResponse.newBuilder().setTotalAmount(totalAmount.get()).build());
    responseObserver.onCompleted();
  }
}
