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
            // 1. İşleyici ve İşlemci (Processor) oluşturulur.
            DirectoryServiceHandler handler = new DirectoryServiceHandler();
            // Processor, gelen RPC mesajlarını işler (Server Skeleton).
            DirectoryService.Processor<DirectoryServiceHandler> processor =
                    new DirectoryService.Processor<>(handler);

            // 2. Transport ve Protokol tanımlanır.
            TServerTransport serverTransport = new TServerSocket(9090); // Port 9090

            TServer.Args tArgs = new TServer.Args(serverTransport)
                    .processor(processor)
                    .protocolFactory(new TBinaryProtocol.Factory());

            // TSimpleServer, basit, senkron bir sunucudur.
            TServer server = new TSimpleServer(tArgs);

            System.out.println("Java Thrift Server 9090 portunda başladı (Senkron)...");
            // RPC isteği gelene kadar engellenir (Synchronous Termination).
            server.serve();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}