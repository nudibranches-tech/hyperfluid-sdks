// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AcceptInvitationTest {

    @Test
    void acceptInvitation() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .acceptInvitation()
                .acceptInvitation(
                        "token",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AcceptInvitationBody.class, "{}"));
        assertEquals(List.of("POST /api/v1/invitations/token/accept"), mock.requests);
    }
}
