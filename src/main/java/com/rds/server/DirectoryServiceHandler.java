package com.rds.server;

import com.rds.service.DirectoryService;
import com.rds.service.IOError;
import org.apache.thrift.TException;

import java.io.File;
import java.util.Arrays;
import java.util.List;

public class DirectoryServiceHandler implements DirectoryService.Iface {

    @Override
    public List<String> listDirectory(String path) throws IOError, TException {
        System.out.println("[SERVER] Remote Directory Read Request Received: " + path);

        File directory = new File(path);

        // Partial Failure Management: Checking the existence and type of the folder
        if (!directory.exists()) {
            System.err.println("[SERVER] Error: Path not found.");
            throw new IOError(404, "File/Folder does not exist: " + path);
        }
        if (!directory.isDirectory()) {
            System.err.println("[SERVER] Error: Path is not a folder.");
            // Listing of a folder's content was requested, but the path is a file.
            throw new IOError(400, "The specified path is not a folder.");
        }

        String[] contents = directory.list();

        if (contents == null) {
            System.err.println("[SERVER] Error: No read permission.");
            throw new IOError(403, "Could not read folder content (permission error).");
        }

        // RPC Data Model Conversion: Converting Java String array to List<String>
        return Arrays.asList(contents);
    }
}