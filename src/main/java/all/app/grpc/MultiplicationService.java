package all.app.grpc;


import io.grpc.stub.StreamObserver;

public class MultiplicationService extends MultiplicationGrpc.MultiplicationImplBase {

    @Override
    public void getMultiplicationTable(MultiplicationOuterClass.MultiplicationRequest request,
                                       StreamObserver<MultiplicationOuterClass.MultiplicationResponse> responseObserver) {

        int nombre = request.getNombre();
        int limite = request.getLimite();

        for (int i = 1; i <= limite; i++) {
            String result = nombre + " x " + i + " = " + (nombre * i);

            MultiplicationOuterClass.MultiplicationResponse response = MultiplicationOuterClass.MultiplicationResponse.newBuilder()
                    .setResultat(result)
                    .build();

            responseObserver.onNext(response);
        }

        responseObserver.onCompleted();
    }
}
