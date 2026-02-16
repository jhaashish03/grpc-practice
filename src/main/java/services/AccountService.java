package services;

import com.google.common.util.concurrent.Uninterruptibles;
import com.google.protobuf.Empty;
import io.grpc.stub.StreamObserver;
import models.practice.*;
import requestHandlers.ClientStreamHandlers;
import services.practice.AccountServiceGrpc;

import java.util.List;

public class AccountService extends AccountServiceGrpc.AccountServiceImplBase {

  @Override
  public void getAllPersons(Empty request, StreamObserver<AllPersonResponse> responseObserver) {
    Person person1 = Person.newBuilder()
        .setName("ashish")
        .setAge(25).build();
    Person person2 = Person.newBuilder().setName("Raj")
        .setAge(25).build();
    responseObserver.onNext(
        AllPersonResponse.newBuilder().addAllPersons(List.of(person1, person2)).build());
    responseObserver.onCompleted();
  }

  @Override
  public StreamObserver<ClientStreamRequest> getClientStreaming(
      StreamObserver<ClientStreamResponse> responseObserver
  ) {
    return new ClientStreamHandlers(responseObserver);
  }

  @Override
  public void getServerStreamingResponse(
      GetStreamingRequest request,
      StreamObserver<GetStreamingResponse> responseObserver
  ) {
    int num=request.getAmount();
    while (num>0){
      responseObserver.onNext(GetStreamingResponse.newBuilder().setSplitAmount(num-10).build());
      num-=10;
      Uninterruptibles.sleepUninterruptibly(2,java.util.concurrent.TimeUnit.SECONDS);
    }
    responseObserver.onCompleted();
  }
}
