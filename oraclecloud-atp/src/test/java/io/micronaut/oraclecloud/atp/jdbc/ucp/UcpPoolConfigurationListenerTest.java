package io.micronaut.oraclecloud.atp.jdbc.ucp;

import io.micronaut.configuration.jdbc.ucp.DatasourceConfiguration;
import io.micronaut.context.BeanLocator;
import io.micronaut.context.event.BeanInitializingEvent;
import io.micronaut.oraclecloud.atp.jdbc.AutonomousDatabaseConfiguration;
import io.micronaut.oraclecloud.atp.jdbc.OracleWalletArchiveProvider;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UcpPoolConfigurationListenerTest {

    @Test
    void testGetOrder() {
        BeanLocator beanLocator = mock(BeanLocator.class);
        UcpPoolConfigurationListener listener = new UcpPoolConfigurationListener(null, beanLocator);
        
        assertEquals(UcpPoolConfigurationListener.POSITION, listener.getOrder());
    }

    @Test
    void testOnInitializedWithoutAutonomousConfig() {
        BeanLocator beanLocator = mock(BeanLocator.class);
        when(beanLocator.findBean(eq(AutonomousDatabaseConfiguration.class), any())).thenReturn(java.util.Optional.empty());
        
        UcpPoolConfigurationListener listener = new UcpPoolConfigurationListener(null, beanLocator);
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
        
        UcpPoolConfigurationListener listener = new UcpPoolConfigurationListener(null, beanLocator);
        DatasourceConfiguration config = mock(DatasourceConfiguration.class);
        when(config.getName()).thenReturn("default");
        
        BeanInitializingEvent<DatasourceConfiguration> event = mock(BeanInitializingEvent.class);
        when(event.getBean()).thenReturn(config);
        
        DatasourceConfiguration result = listener.onInitialized(event);
        
        assertSame(config, result);
        verify(config, never()).setUrl(anyString());
    }
}
