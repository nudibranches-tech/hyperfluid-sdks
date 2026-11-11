// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ListIdentityProvidersTest {

    @Test
    void listInvitationIdentityProviders() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"alias\":\"sample\",\"display_name\":\"sample\",\"enforced\":false}]");
        mock.client.listIdentityProviders().listInvitationIdentityProviders("token");
        assertEquals(List.of("GET /api/v1/invitations/token/identity-providers"), mock.requests);
    }
}
