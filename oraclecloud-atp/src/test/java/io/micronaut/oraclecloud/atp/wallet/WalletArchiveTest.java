package io.micronaut.oraclecloud.atp.wallet;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class WalletArchiveTest {

    @Test
    void testServiceAlias() {
        Wallet wallet = mock(Wallet.class);
        when(wallet.serviceAlias()).thenReturn("mydb_high");
        TNSNames tnsNames = mock(TNSNames.class);
        
        WalletArchive archive = new WalletArchive(wallet, tnsNames);
        
        assertEquals("mydb_high", archive.serviceAlias());
        verify(wallet).serviceAlias();
    }

    @Test
    void testWith() {
        Wallet wallet = mock(Wallet.class);
        Wallet newWallet = mock(Wallet.class);
        when(wallet.with("mydb_medium")).thenReturn(newWallet);
        TNSNames tnsNames = mock(TNSNames.class);
        
        WalletArchive archive = new WalletArchive(wallet, tnsNames);
        WalletArchive newArchive = archive.with("mydb_medium");
        
        assertNotNull(newArchive);
        verify(wallet).with("mydb_medium");
    }

    @Test
    void testConstructorRequiresNonNullWallet() {
        TNSNames tnsNames = mock(TNSNames.class);
        
        assertThrows(NullPointerException.class, () -> new WalletArchive(null, tnsNames));
    }
}
