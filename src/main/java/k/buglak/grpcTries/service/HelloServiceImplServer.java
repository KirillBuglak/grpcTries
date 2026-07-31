package k.buglak.grpcTries.service;

import io.grpc.stub.StreamObserver;
import k.buglak.grpc.Greeting;
import k.buglak.grpc.HelloServiceGrpc;

public class HelloServiceImplServer extends HelloServiceGrpc.HelloServiceImplBase {


    @Override
    public void sayHello(Greeting.HelloRequest request, StreamObserver<Greeting.HelloResponse> responseObserver) {
        System.err.println(request);

        for (int i = 0; i < 3; i++) {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            Greeting.HelloResponse response = Greeting.HelloResponse
                    .newBuilder()
                    .setGreeting("Hello from server " + request.getName())
                    .build();

            responseObserver.onNext(response);
        }

        responseObserver.onCompleted();
    }
}
