// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class RegisterInvitationTest {

    @Test
    void registerInvitation() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .registerInvitation()
                .registerInvitation(
                        "token",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.RegisterInvitationRequest.class,
                                "{\"first_name\":\"sample\",\"last_name\":\"sample\",\"password\":\"sample\"}"));
        assertEquals(List.of("POST /api/v1/invitations/token/register"), mock.requests);
    }
}
