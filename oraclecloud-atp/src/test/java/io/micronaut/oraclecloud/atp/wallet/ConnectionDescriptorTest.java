package io.micronaut.oraclecloud.atp.wallet;

import io.micronaut.oraclecloud.atp.wallet.datasource.OracleDataSourceAttributes;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class ConnectionDescriptorTest {

    @Test
    void testConfigureWithSimpleDescriptor() throws IOException {
        String descriptor = "(DESCRIPTION=(ADDRESS=(PROTOCOL=TCP)(HOST=example.com)(PORT=1521))(CONNECT_DATA=(SERVICE_NAME=mydb)))";
        ConnectionDescriptor connectionDescriptor = new ConnectionDescriptor(descriptor);
        
        TestDataSource dataSource = new TestDataSource();
        connectionDescriptor.configure(dataSource);
        
        assertEquals("jdbc:oracle:thin:@" + descriptor, dataSource.url());
    }

    @Test
    void testConfigureWithComplexDescriptor() throws IOException {
        String descriptor = "(DESCRIPTION=(ADDRESS_LIST=(ADDRESS=(PROTOCOL=TCPS)(HOST=host1)(PORT=1522))(ADDRESS=(PROTOCOL=TCPS)(HOST=host2)(PORT=1522)))(CONNECT_DATA=(SERVICE_NAME=service_high)))";
        ConnectionDescriptor connectionDescriptor = new ConnectionDescriptor(descriptor);
        
        TestDataSource dataSource = new TestDataSource();
        connectionDescriptor.configure(dataSource);
        
        assertTrue(dataSource.url().startsWith("jdbc:oracle:thin:@"));
        assertTrue(dataSource.url().contains("PROTOCOL=TCPS"));
        assertTrue(dataSource.url().contains("service_high"));
    }

    private static class TestDataSource implements OracleDataSourceAttributes {
        private String url;
        private String user;
        private char[] password;
        private javax.net.ssl.SSLContext sslContext;

        @Override
        public String url() {
            return url;
        }

        @Override
        public OracleDataSourceAttributes url(String url) {
            this.url = url;
            return this;
        }

        @Override
        public String user() {
            return user;
        }

        @Override
        public OracleDataSourceAttributes user(String user) {
            this.user = user;
            return this;
        }

        @Override
        public char[] password() {
            return password;
        }

        @Override
        public OracleDataSourceAttributes password(char[] password) {
            this.password = password;
            return this;
        }

        @Override
        public javax.net.ssl.SSLContext sslContext() {
            return sslContext;
        }

        @Override
        public OracleDataSourceAttributes sslContext(javax.net.ssl.SSLContext sslContext) {
            this.sslContext = sslContext;
            return this;
        }
    }
}
