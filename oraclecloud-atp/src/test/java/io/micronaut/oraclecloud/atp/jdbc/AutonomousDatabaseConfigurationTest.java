package io.micronaut.oraclecloud.atp.jdbc;

import com.oracle.bmc.database.model.GenerateAutonomousDatabaseWalletDetails;
import io.micronaut.context.ApplicationContext;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class AutonomousDatabaseConfigurationTest {

    @Test
    void testConfigurationBinding() {
        ApplicationContext context = ApplicationContext.run(
            Map.of(
                "datasources.default.ocid", "ocid1.autonomousdatabase.test",
                "datasources.default.walletPassword", "MySecretPassword123",
                "datasources.default.walletType", "SINGLE",
                "datasources.default.serviceAlias", "mydb_high"
            )
        );

        AutonomousDatabaseConfiguration config = context.getBean(AutonomousDatabaseConfiguration.class);

        assertEquals("ocid1.autonomousdatabase.test", config.getOcid());
        assertEquals("MySecretPassword123", config.getWalletPassword());
        assertEquals(GenerateAutonomousDatabaseWalletDetails.GenerateType.Single, config.getWalletType());
        assertEquals("mydb_high", config.getServiceAlias());

        context.close();
    }

    @Test
    void testConfigurationWithDefaults() {
        ApplicationContext context = ApplicationContext.run(
            Map.of(
                "datasources.default.ocid", "ocid1.autonomousdatabase.test",
                "datasources.default.walletPassword", "MySecretPassword123"
            )
        );

        AutonomousDatabaseConfiguration config = context.getBean(AutonomousDatabaseConfiguration.class);

        assertEquals("ocid1.autonomousdatabase.test", config.getOcid());
        assertEquals("MySecretPassword123", config.getWalletPassword());
        assertNull(config.getWalletType());
        assertNull(config.getServiceAlias());

        context.close();
    }

    @Test
    void testSettersAndGetters() {
        AutonomousDatabaseConfiguration config = new AutonomousDatabaseConfiguration("test");

        config.setOcid("ocid1.test");
        config.setWalletPassword("password");
        config.setWalletType(GenerateAutonomousDatabaseWalletDetails.GenerateType.All);
        config.setServiceAlias("alias");

        assertEquals("ocid1.test", config.getOcid());
        assertEquals("password", config.getWalletPassword());
        assertEquals(GenerateAutonomousDatabaseWalletDetails.GenerateType.All, config.getWalletType());
        assertEquals("alias", config.getServiceAlias());
    }
}
