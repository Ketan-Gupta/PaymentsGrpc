package com.grpc.payments.service;

import com.grpc.payments.PaymentsRequest;
import com.grpc.payments.PaymentsResponse;
import com.grpc.payments.PaymentsServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Date;

@GrpcService
public class PaymentsServiceImpl extends PaymentsServiceGrpc.PaymentsServiceImplBase {

    private static final Logger log = LoggerFactory.getLogger(PaymentsServiceImpl.class);

    @Override
    public void getPayments(PaymentsRequest request, StreamObserver<PaymentsResponse> responseObserver) {
        log.info("Fetching Payment Details");
        PaymentsResponse paymentsResponse = PaymentsResponse.newBuilder()
                .setPaymentId(request.getPaymentId())
                .setAmount(175.22)
                .setTimestamp(new Date().toString())
                .build();

        responseObserver.onNext(paymentsResponse);
        responseObserver.onCompleted();
    }
}
