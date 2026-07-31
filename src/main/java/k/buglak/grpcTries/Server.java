package k.buglak.grpcTries;

import io.grpc.ServerBuilder;
import k.buglak.grpcTries.service.HelloServiceImplServer;

import java.io.IOException;

public class Server {
	public static void main(String[] args) throws IOException, InterruptedException {
		io.grpc.Server server = ServerBuilder.forPort(8080).addService(new HelloServiceImplServer()).build();

		server.start();

		System.err.println("Server started");

		server.awaitTermination();
	}
}
