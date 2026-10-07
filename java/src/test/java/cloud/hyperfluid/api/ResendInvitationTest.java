// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ResendInvitationTest {

    @Test
    void resendOrganizationInvitation() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .resendInvitation()
                .resendOrganizationInvitation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations/3fa85f64-5717-4562-b3fc-2c963f66afa6/resend"),
                mock.requests);
    }
}
