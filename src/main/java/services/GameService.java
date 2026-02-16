package services;

import games.practice.GameResponse;
import games.practice.GuessNumberGrpc;
import games.practice.GuessRequest;
import games.practice.GuessResponse;
import io.grpc.stub.StreamObserver;
import requestHandlers.GameServiceRequestHandler;

public class GameService extends GuessNumberGrpc.GuessNumberImplBase {

  @Override
  public StreamObserver<GuessRequest> makeGuess(StreamObserver<GameResponse> responseObserver) {
    return new GameServiceRequestHandler(responseObserver);
  }
}
