package io.micronaut.oraclecloud.atp.jdbc.hikari;

import io.micronaut.configuration.jdbc.hikari.DatasourceConfiguration;
import io.micronaut.context.BeanLocator;
import io.micronaut.context.event.BeanInitializingEvent;
import io.micronaut.oraclecloud.atp.jdbc.AutonomousDatabaseConfiguration;
import io.micronaut.oraclecloud.atp.jdbc.OracleWalletArchiveProvider;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class HikariPoolConfigurationListenerTest {

    @Test
    void testGetOrder() {
        BeanLocator beanLocator = mock(BeanLocator.class);
        HikariPoolConfigurationListener listener = new HikariPoolConfigurationListener(null, beanLocator);
        
        assertEquals(HikariPoolConfigurationListener.POSITION, listener.getOrder());
    }

    @Test
    void testOnInitializedWithoutAutonomousConfig() {
        BeanLocator beanLocator = mock(BeanLocator.class);
        when(beanLocator.findBean(eq(AutonomousDatabaseConfiguration.class), any())).thenReturn(java.util.Optional.empty());
        
        HikariPoolConfigurationListener listener = new HikariPoolConfigurationListener(null, beanLocator);
        DatasourceConfiguration config = mock(DatasourceConfiguration.class);
        when(config.getName()).thenReturn("default");
        
        BeanInitializingEvent<DatasourceConfiguration> event = mock(BeanInitializingEvent.class);
        when(event.getBean()).thenReturn(config);
        
        DatasourceConfiguration result = listener.onInitialized(event);
        
        assertSame(config, result);
        verify(config, never()).setUrl(anyString());
    }

    @Test
    void testOnInitializedWithIncompleteAutonomousConfig() {
        AutonomousDatabaseConfiguration atpConfig = new AutonomousDatabaseConfiguration("default");
        atpConfig.setOcid("ocid1.test");
        
        BeanLocator beanLocator = mock(BeanLocator.class);
        when(beanLocator.findBean(eq(AutonomousDatabaseConfiguration.class), any()))
            .thenReturn(java.util.Optional.of(atpConfig));
        
        HikariPoolConfigurationListener listener = new HikariPoolConfigurationListener(null, beanLocator);
        DatasourceConfiguration config = mock(DatasourceConfiguration.class);
        when(config.getName()).thenReturn("default");
        
        BeanInitializingEvent<DatasourceConfiguration> event = mock(BeanInitializingEvent.class);
        when(event.getBean()).thenReturn(config);
        
        DatasourceConfiguration result = listener.onInitialized(event);
        
        assertSame(config, result);
        verify(config, never()).setUrl(anyString());
    }
}
