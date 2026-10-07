// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class RedeemInvitationTest {

    @Test
    void redeemInvitation() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.redeemInvitation().redeemInvitation("token");
        assertEquals(List.of("POST /api/v1/invitations/token/redeem"), mock.requests);
    }
}
