package com.rds.server;

import com.rds.service.DirectoryService;
import org.apache.thrift.server.TServer;
import org.apache.thrift.server.TSimpleServer;
import org.apache.thrift.transport.TServerSocket;
import org.apache.thrift.transport.TServerTransport;
import org.apache.thrift.protocol.TBinaryProtocol;

public class ServerMain {
    public static void main(String[] args) {
        try {
            // 1. Create the Handler and Processor (Server Skeleton).
            DirectoryServiceHandler handler = new DirectoryServiceHandler();
            // The Processor processes incoming RPC messages (Server Skeleton).
            DirectoryService.Processor<DirectoryServiceHandler> processor =
                    new DirectoryService.Processor<>(handler);

            // 2. Define Transport and Protocol.
            TServerTransport serverTransport = new TServerSocket(9090); // Port 9090

            TServer.Args tArgs = new TServer.Args(serverTransport)
                    .processor(processor)
                    .protocolFactory(new TBinaryProtocol.Factory());

            // TSimpleServer is a simple, synchronous server.
            TServer server = new TSimpleServer(tArgs);

            System.out.println("Java Thrift Server started on port 9090 (Synchronous)...");
            // The process blocks until an RPC request comes (Synchronous Termination).
            server.serve();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}