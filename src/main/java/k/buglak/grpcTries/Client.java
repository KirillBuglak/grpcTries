package k.buglak.grpcTries;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import k.buglak.grpc.Greeting;
import k.buglak.grpc.HelloServiceGrpc;

import java.util.Iterator;

public class Client {
	public static void main(String[] args) {
		ManagedChannel channel = ManagedChannelBuilder.forTarget("localhost:8080")
				.usePlaintext()
				.build();

		HelloServiceGrpc.HelloServiceBlockingStub stub = HelloServiceGrpc.newBlockingStub(channel);

		Greeting.HelloRequest request = Greeting.HelloRequest.newBuilder().setName("Greg").build();

		Iterator<Greeting.HelloResponse> response = stub.sayHello(request);
		while (response.hasNext()) {
			System.err.println(response.next());
		}

		channel.shutdownNow();
	}
}
