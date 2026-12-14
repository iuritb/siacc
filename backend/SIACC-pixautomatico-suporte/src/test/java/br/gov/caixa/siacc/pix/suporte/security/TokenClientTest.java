package br.gov.caixa.siacc.pix.suporte.security;

import br.gov.caixa.siacc.pix.suporte.client.dto.ResponsavelDTO;
import br.gov.caixa.siacc.pix.suporte.enums.Environment;
import br.gov.caixa.siacc.pix.suporte.util.SystemProperties;
import io.vertx.core.http.HttpServerRequest;
import io.vertx.core.net.SocketAddress;
import jakarta.json.JsonString;

import org.eclipse.microprofile.jwt.JsonWebToken;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@ExtendWith(MockitoExtension.class)
class TokenClientTest {

    private static final String USER = "user";
    private static final String NAME = "name";
    private static final String EMAIL = "email@example.com";
    private static final String ISS = "issuer";
    private static final String AZP = "azp";
    private static final String SCOPE = "scope";
    private static final String JTI = "jti";
    private static final String CLIENT_ID = "clientId";
    private static final String CNPJ = "00360305000104";
    private static final String UNIDADE = "4111";
    private static final String RAW_TOKEN = "rawToken";
    private static final String IP_ADDRESS = "127.0.0.1";
    private static final String SERVICE_USERNAME = "SIBCS019";

    @Mock
    private JsonWebToken token;

    @Mock
    private SystemProperties systemProperties;

    @Mock
    private HttpServerRequest request;

    private TokenClient tokenClient;

    @BeforeEach
    void setUp() {
        tokenClient = new TokenClient();
        tokenClient.token = token;
        tokenClient.systemProperties = systemProperties;
        tokenClient.request = request;
    }

    @Test
    void testHasAuthorization() {
        when(token.getRawToken()).thenReturn(RAW_TOKEN);
        assertTrue(tokenClient.hasAuthorization());
    }

    @Test
    void testUsuario() {
    	Map<String,Collection<JsonString>> roles = new HashMap<>(0);
        doReturn(roles).when(token).getClaim("roles");
    	
        when(token.getClaim("preferred_username")).thenReturn(USER);
        when(token.getClaim("name")).thenReturn(NAME);
        when(token.getClaim("email")).thenReturn(EMAIL);
        when(token.getClaim("iss")).thenReturn(ISS);
        when(token.getClaim("azp")).thenReturn(AZP);
        when(token.getClaim(SCOPE)).thenReturn(SCOPE);
        when(token.getClaim("jti")).thenReturn(JTI);
        when(token.getClaim(CLIENT_ID)).thenReturn(CLIENT_ID);
        when(token.getClaim("cnpj")).thenReturn(CNPJ);
        when(token.getClaim("co-unidade")).thenReturn(UNIDADE);
        when(token.getRawToken()).thenReturn(RAW_TOKEN);
        when(token.getClaim("service_username")).thenReturn(SERVICE_USERNAME);

        SocketAddress socketAddress = mock(SocketAddress.class);
        when(request.remoteAddress()).thenReturn(socketAddress);
        when(socketAddress.hostAddress()).thenReturn(IP_ADDRESS);
        when(systemProperties.getApplicationEnvironment()).thenReturn(Environment.DES);

        ResponsavelDTO responsavel = tokenClient.usuario();

        assertNotNull(responsavel);
        assertNotNull(responsavel.getPerfis());
        
        assertEquals(USER, responsavel.getUsuario());
        assertEquals(NAME, responsavel.getNome());
        assertEquals(EMAIL, responsavel.getEmail());
        assertEquals(ISS, responsavel.getEntidade());
        assertEquals(AZP, responsavel.getOrigem());
        assertEquals(SCOPE, responsavel.getEscopo());
        assertEquals(JTI, responsavel.getId());
//        assertEquals(CLIENT_ID, responsavel.getClientId());
        assertEquals(CNPJ, responsavel.getCnpj());
        assertEquals(UNIDADE, responsavel.getUnidade());
        assertEquals(RAW_TOKEN, responsavel.getRawToken());
        assertEquals(IP_ADDRESS, responsavel.getEnderecoIp());
    }
}
