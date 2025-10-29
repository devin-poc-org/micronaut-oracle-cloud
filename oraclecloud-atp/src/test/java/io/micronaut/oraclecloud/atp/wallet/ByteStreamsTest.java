package io.micronaut.oraclecloud.atp.wallet;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class ByteStreamsTest {

    private final ByteStreams byteStreams = new ByteStreams();

    @Test
    void testReader() {
        String testContent = "Test content with UTF-8: 你好";
        InputStream inputStream = new ByteArrayInputStream(testContent.getBytes(StandardCharsets.UTF_8));
        
        assertNotNull(ByteStreams.reader(inputStream));
    }

    @Test
    void testAsByteArrayFromInputStream() throws IOException {
        String testContent = "Test content";
        InputStream inputStream = new ByteArrayInputStream(testContent.getBytes(StandardCharsets.UTF_8));
        
        byte[] result = byteStreams.asByteArray(inputStream);
        
        assertArrayEquals(testContent.getBytes(StandardCharsets.UTF_8), result);
    }

    @Test
    void testAsString() throws IOException {
        String testContent = "Test content with special chars: @#$%";
        InputStream inputStream = new ByteArrayInputStream(testContent.getBytes(StandardCharsets.UTF_8));
        
        String result = byteStreams.asString(inputStream);
        
        assertEquals(testContent, result);
    }

    @Test
    void testAsInputStream() {
        byte[] testBytes = "Test content".getBytes(StandardCharsets.UTF_8);
        
        InputStream result = byteStreams.asInputStream(testBytes);
        
        assertNotNull(result);
        assertInstanceOf(ByteArrayInputStream.class, result);
    }

    @Test
    void testCopy() throws IOException {
        String testContent = "Test content for copy";
        InputStream inputStream = new ByteArrayInputStream(testContent.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        
        long bytesCopied = byteStreams.copy(inputStream, outputStream);
        
        assertEquals(testContent.length(), bytesCopied);
        assertArrayEquals(testContent.getBytes(StandardCharsets.UTF_8), outputStream.toByteArray());
    }

    @Test
    void testCopyWithNullInputs() throws IOException {
        assertEquals(-1, byteStreams.copy(null, new ByteArrayOutputStream()));
        assertEquals(-1, byteStreams.copy(new ByteArrayInputStream(new byte[0]), null));
    }

    @Test
    void testUncloseable() throws IOException {
        InputStream original = new ByteArrayInputStream("test".getBytes(StandardCharsets.UTF_8));
        InputStream uncloseable = byteStreams.uncloseable(original);
        
        uncloseable.close();
        
        assertEquals('t', original.read());
    }
}
