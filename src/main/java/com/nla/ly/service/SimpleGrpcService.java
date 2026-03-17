package com.nla.ly.service;

import com.nla.ly.grpc.HelloReply;
import com.nla.ly.grpc.HelloRequest;
import com.nla.ly.grpc.SimpleGrpc;
import io.grpc.stub.StreamObserver;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
public class SimpleGrpcService extends SimpleGrpc.SimpleImplBase {
    public static final Log LOG = LogFactory.getLog(SimpleGrpcService.class);

    @Override
    public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
        LOG.info("sayHello"+request.getName());
        if (request.getName().equals("error")) {
            throw new IllegalArgumentException("error"+request.getName());
        }
        if (request.getName().equals("internal"+request.getName())) {
            throw new RuntimeException("internal"+request.getName());
        }
        HelloReply reply=HelloReply.newBuilder().setMessage("hello"+request.getName() ).build();
        responseObserver.onNext(reply);
        responseObserver.onCompleted();
    }


    @Override
    public void streamHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
        LOG.info("streamHello"+request.getName());
        int count=0;
        while (count<10) {
            HelloReply reply=HelloReply.newBuilder().setMessage("Hlllo"+count).build();
            count++;
            responseObserver.onNext(reply);
        }
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e) {
            responseObserver.onError(e);
            throw new RuntimeException(e);
        }
        responseObserver.onCompleted();
    }
}
