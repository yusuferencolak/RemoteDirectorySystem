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
        System.out.println("[SERVER] Uzak Klasör Okuma İsteği Alındı: " + path);

        File directory = new File(path);

        // Kısmi Arıza Yönetimi: Klasörün varlığını ve tipini kontrol etme
        if (!directory.exists()) {
            System.err.println("[SERVER] Hata: Yol bulunamadı.");
            throw new IOError(404, "Dosya/Klasör mevcut değil: " + path);
        }
        if (!directory.isDirectory()) {
            System.err.println("[SERVER] Hata: Yol klasör değil.");
            // Bir klasörün içeriğini listelemesi istendi, ancak yol bir dosya.
            throw new IOError(400, "Belirtilen yol bir klasör değil.");
        }

        String[] contents = directory.list();

        if (contents == null) {
            System.err.println("[SERVER] Hata: Okuma izni yok.");
            throw new IOError(403, "Klasör içeriği okunamadı (erişim izni hatası).");
        }

        // RPC Veri Modeli Dönüşümü: Java String dizisini List<String>'e çevir
        return Arrays.asList(contents);
    }
}