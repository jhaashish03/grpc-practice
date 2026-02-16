package requestHandlers;

import games.practice.*;
import io.grpc.Metadata;
import io.grpc.Status;
import io.grpc.protobuf.ProtoUtils;
import io.grpc.stub.StreamObserver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public class GameServiceRequestHandler implements StreamObserver<GuessRequest> {

  private static final Logger log = LoggerFactory.getLogger(GameServiceRequestHandler.class);
  private final StreamObserver<GameResponse> responseObserver;
  private final Integer GUESS_NUMBER;
  private final AtomicInteger atomicInteger = new AtomicInteger();

  public GameServiceRequestHandler(StreamObserver<GameResponse> responseObserver) {
    this.responseObserver = responseObserver;
    GUESS_NUMBER = ThreadLocalRandom.current().nextInt(1, 100);
  }

  @Override
  public void onNext(GuessRequest guessRequest) {
    if (guessRequest.getGuess() == 0) {
     /* var key=ProtoUtils.keyForProto(ErrorResponse.getDefaultInstance());
      Metadata trailers = new Metadata();
      trailers.put(key, ErrorResponse.newBuilder().setMessage("Guess cannot be zero").build());
      responseObserver.onError(Status.INVALID_ARGUMENT.asRuntimeException(trailers));*/
    responseObserver.onNext(GameResponse.newBuilder().setErrorResponse(
        ErrorResponse.newBuilder().setStatusCode(StatusCodes.INVALID_AURGUMENT).setMessage("Guess number cannot be zero").build()).build());
    return;
    }
    if (guessRequest.getGuess() > GUESS_NUMBER) {
      responseObserver.onNext(GameResponse.newBuilder().setGuessResponse(
          GuessResponse.newBuilder().setAttempt(atomicInteger.incrementAndGet()).setResult(
              Result.TOO_HIGH).build()).build());
    } else if (guessRequest.getGuess() < GUESS_NUMBER) {
      responseObserver.onNext(GameResponse.newBuilder().setGuessResponse(
          GuessResponse.newBuilder().setAttempt(atomicInteger.incrementAndGet()).setResult(
              Result.TOO_LOW).build()).build());
    } else {
      responseObserver.onNext(
          GameResponse.newBuilder().setGuessResponse(
              GuessResponse.newBuilder().setAttempt(atomicInteger.incrementAndGet()).setResult(
              Result.CORRECT).build()).build());
      responseObserver.onCompleted();
    }
  }

  @Override
  public void onError(Throwable throwable) {
    log.info("Game Service Error");
  }

  @Override
  public void onCompleted() {
    responseObserver.onCompleted();
  }
}
