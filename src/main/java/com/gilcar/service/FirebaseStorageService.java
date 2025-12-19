package com.gilcar.service;

import com.google.cloud.storage.Blob;
import com.google.cloud.storage.Bucket;
import com.google.firebase.cloud.StorageClient;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FirebaseStorageService {

    public String subirImagen(MultipartFile file) {
        try {
            Bucket bucket = StorageClient.getInstance().bucket();

            String fileName = "vehiculos/" + UUID.randomUUID() + "-" + file.getOriginalFilename();
            Blob blob = bucket.create(fileName, file.getBytes(), file.getContentType());

            // URL pública compatible
            return "https://firebasestorage.googleapis.com/v0/b/"
                    + bucket.getName()
                    + "/o/"
                    + URLEncoder.encode(blob.getName(), StandardCharsets.UTF_8)
                    + "?alt=media";

        } catch (Exception e) {
            System.out.println("🔥 ERROR REAL Firebase Upload: " + e.getMessage());
            e.printStackTrace(); // <-- ESTO ES LO CLAVE
            throw new RuntimeException("Error subiendo imagen a Firebase", e);
        }
    }
}
