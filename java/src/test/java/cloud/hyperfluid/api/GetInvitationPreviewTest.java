// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class GetInvitationPreviewTest {

    @Test
    void previewInvitation() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"email\":\"alice@example.com\",\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"inviter_name\":\"sample\",\"is_accepted\":true,\"is_declined\":false,\"is_expired\":true,\"organization_name\":\"sample\",\"organization_slug\":\"sample\"}");
        mock.client.getInvitationPreview().previewInvitation("token");
        assertEquals(List.of("GET /api/v1/invitations/token/preview"), mock.requests);
    }
}
