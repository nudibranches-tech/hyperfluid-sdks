// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AccessRequestsAccessDirectChangesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"changes\":[{\"actor_unknown\":true,\"change\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"untrusted_text\":{}}],\"unacknowledged\":-2147483648}");
        mock.client
                .accessRequests()
                .access()
                .directChanges()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/direct-changes"),
                mock.requests);
    }

    @Test
    void acknowledge() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"actor_unknown\":false,\"change\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"untrusted_text\":{}}");
        mock.client
                .accessRequests()
                .access()
                .directChanges()
                .acknowledge(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AcknowledgeDirectAccessChangeBody.class,
                                "{\"note\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/direct-changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/acknowledge"),
                mock.requests);
    }
}
