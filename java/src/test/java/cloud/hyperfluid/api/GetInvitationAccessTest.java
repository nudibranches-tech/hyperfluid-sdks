// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class GetInvitationAccessTest {

    @Test
    void retrieveOrganizationInvitationAccess() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"assignments\":[{\"by_platform\":false,\"from_legacy\":true,\"role_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"role_name\":\"sample\",\"scope\":{\"environments\":[{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"slug\":\"sample\"}],\"type\":\"organization\"}}],\"groups\":[{\"by_platform\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\"}],\"mode\":\"legacy\"}");
        mock.client
                .getInvitationAccess()
                .retrieveOrganizationInvitationAccess(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access"),
                mock.requests);
    }
}
