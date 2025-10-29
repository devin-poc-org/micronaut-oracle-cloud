package io.micronaut.oraclecloud.atp.wallet;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class TNSNamesTest {

    private static final String SAMPLE_TNS_CONTENT = """
        mydb_high = (DESCRIPTION=(ADDRESS=(PROTOCOL=TCPS)(HOST=example.oracle.com)(PORT=1522))(CONNECT_DATA=(SERVICE_NAME=mydb_high.example.oraclecloud.com)))
        
        mydb_medium = (DESCRIPTION=(ADDRESS=(PROTOCOL=TCPS)(HOST=example.oracle.com)(PORT=1522))(CONNECT_DATA=(SERVICE_NAME=mydb_medium.example.oraclecloud.com)))
        """;

    @Test
    void testReadTnsNames() throws IOException {
        InputStream content = new ByteArrayInputStream(SAMPLE_TNS_CONTENT.getBytes(StandardCharsets.UTF_8));
        
        TNSNames tnsNames = TNSNames.read(content);
        
        assertNotNull(tnsNames);
        assertFalse(tnsNames.isEmpty());
    }

    @Test
    void testConnectionDescriptor() throws IOException {
        InputStream content = new ByteArrayInputStream(SAMPLE_TNS_CONTENT.getBytes(StandardCharsets.UTF_8));
        TNSNames tnsNames = TNSNames.read(content);
        
        ConnectionDescriptor descriptor = tnsNames.connectionDescriptor("mydb_high");
        
        assertNotNull(descriptor);
    }

    @Test
    void testConnectionDescriptorCaseInsensitive() throws IOException {
        InputStream content = new ByteArrayInputStream(SAMPLE_TNS_CONTENT.getBytes(StandardCharsets.UTF_8));
        TNSNames tnsNames = TNSNames.read(content);
        
        ConnectionDescriptor descriptor1 = tnsNames.connectionDescriptor("mydb_high");
        ConnectionDescriptor descriptor2 = tnsNames.connectionDescriptor("MYDB_HIGH");
        ConnectionDescriptor descriptor3 = tnsNames.connectionDescriptor("MyDb_HiGh");
        
        assertNotNull(descriptor1);
        assertNotNull(descriptor2);
        assertNotNull(descriptor3);
    }

    @Test
    void testConnectionDescriptorNotFound() throws IOException {
        InputStream content = new ByteArrayInputStream(SAMPLE_TNS_CONTENT.getBytes(StandardCharsets.UTF_8));
        TNSNames tnsNames = TNSNames.read(content);
        
        ConnectionDescriptor descriptor = tnsNames.connectionDescriptor("nonexistent");
        
        assertNull(descriptor);
    }

    @Test
    void testTnsEntries() throws IOException {
        InputStream content = new ByteArrayInputStream(SAMPLE_TNS_CONTENT.getBytes(StandardCharsets.UTF_8));
        TNSNames tnsNames = TNSNames.read(content);
        
        assertFalse(tnsNames.tnsEntries().isEmpty());
        assertEquals(2, tnsNames.tnsEntries().size());
    }

    @Test
    void testEmptyTnsNames() throws IOException {
        InputStream content = new ByteArrayInputStream("".getBytes(StandardCharsets.UTF_8));
        
        TNSNames tnsNames = TNSNames.read(content);
        
        assertTrue(tnsNames.isEmpty());
        assertTrue(tnsNames.tnsEntries().isEmpty());
    }
}
