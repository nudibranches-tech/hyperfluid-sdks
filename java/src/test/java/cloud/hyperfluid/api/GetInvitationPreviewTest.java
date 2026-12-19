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
                        "{\"email\":\"alice@example.com\",\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"inviter_name\":\"sample\",\"is_accepted\":false,\"is_declined\":true,\"is_expired\":false,\"organization_name\":\"sample\",\"organization_slug\":\"sample\"}");
        mock.client.getInvitationPreview().previewInvitation("token");
        assertEquals(List.of("GET /api/v1/invitations/token/preview"), mock.requests);
    }
}
