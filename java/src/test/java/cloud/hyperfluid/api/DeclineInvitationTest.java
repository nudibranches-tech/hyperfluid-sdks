// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DeclineInvitationTest {

    @Test
    void declineInvitation() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.declineInvitation().declineInvitation("token");
        assertEquals(List.of("POST /api/v1/invitations/token/decline"), mock.requests);
    }
}
