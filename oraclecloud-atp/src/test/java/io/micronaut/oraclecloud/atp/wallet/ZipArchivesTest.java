package io.micronaut.oraclecloud.atp.wallet;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import static org.junit.jupiter.api.Assertions.*;

class ZipArchivesTest {

    @Test
    void testOfFromPath(@TempDir Path tempDir) throws IOException {
        Path zipFile = tempDir.resolve("test.zip");
        createTestZipFile(zipFile);
        
        ByteStreams streams = new ByteStreams();
        ZipArchives zipArchives = new ZipArchives(streams);
        
        ZipArchive archive = zipArchives.of(zipFile);
        
        assertNotNull(archive);
    }

    @Test
    void testOfFromInputStream() throws IOException {
        byte[] zipContent = createTestZipContent();
        InputStream inputStream = new ByteArrayInputStream(zipContent);
        
        ByteStreams streams = new ByteStreams();
        ZipArchives zipArchives = new ZipArchives(streams);
        
        ZipArchive archive = zipArchives.of(inputStream);
        
        assertNotNull(archive);
    }

    private void createTestZipFile(Path zipFile) throws IOException {
        try (ZipOutputStream zos = new ZipOutputStream(Files.newOutputStream(zipFile))) {
            ZipEntry entry = new ZipEntry("test.txt");
            zos.putNextEntry(entry);
            zos.write("test content".getBytes());
            zos.closeEntry();
        }
    }

    private byte[] createTestZipContent() throws IOException {
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        try (ZipOutputStream zos = new ZipOutputStream(baos)) {
            ZipEntry entry = new ZipEntry("test.txt");
            zos.putNextEntry(entry);
            zos.write("test content".getBytes());
            zos.closeEntry();
        }
        return baos.toByteArray();
    }
}
