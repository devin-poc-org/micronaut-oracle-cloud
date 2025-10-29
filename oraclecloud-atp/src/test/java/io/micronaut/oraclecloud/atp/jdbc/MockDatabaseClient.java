package io.micronaut.oraclecloud.atp.jdbc;

import com.oracle.bmc.database.Database;
import com.oracle.bmc.database.model.AutonomousDatabase;
import com.oracle.bmc.database.requests.GenerateAutonomousDatabaseWalletRequest;
import com.oracle.bmc.database.requests.GetAutonomousDatabaseRequest;
import com.oracle.bmc.database.responses.GenerateAutonomousDatabaseWalletResponse;
import com.oracle.bmc.database.responses.GetAutonomousDatabaseResponse;
import io.micronaut.context.annotation.Primary;
import io.micronaut.context.annotation.Replaces;
import io.micronaut.context.annotation.Requires;
import jakarta.inject.Singleton;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Singleton
@Replaces(Database.class)
@Primary
@Requires(property = "test.mock.database", value = "true")
public class MockDatabaseClient implements Database {

    private static final String MOCK_WALLET_ZIP = "mock-wallet-content";

    @Override
    public GenerateAutonomousDatabaseWalletResponse generateAutonomousDatabaseWallet(
            GenerateAutonomousDatabaseWalletRequest request) {
        
        InputStream walletStream = new ByteArrayInputStream(MOCK_WALLET_ZIP.getBytes(StandardCharsets.UTF_8));
        
        return GenerateAutonomousDatabaseWalletResponse.builder()
                .inputStream(walletStream)
                .__httpStatusCode__(200)
                .build();
    }

    @Override
    public GetAutonomousDatabaseResponse getAutonomousDatabase(GetAutonomousDatabaseRequest request) {
        AutonomousDatabase autonomousDatabase = AutonomousDatabase.builder()
                .id(request.getAutonomousDatabaseId())
                .dbName("testdb")
                .build();
        
        return GetAutonomousDatabaseResponse.builder()
                .autonomousDatabase(autonomousDatabase)
                .__httpStatusCode__(200)
                .build();
    }

    @Override
    public String getEndpoint() {
        return "https://mock.endpoint.com";
    }

    @Override
    public void setEndpoint(String endpoint) {
    }

    @Override
    public void setRegion(com.oracle.bmc.Region region) {
    }

    @Override
    public void setRegion(String regionId) {
    }

    @Override
    public void refreshClient() {
    }

    @Override
    public void close() {
    }
}
