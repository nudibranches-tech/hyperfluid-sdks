// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsAgentChatPermissionPolicyTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allow_all\":false,\"preset\":\"default\",\"tools\":[{\"action\":\"deny\",\"tool\":\"sample\"}]}");
        mock.client
                .devWorkstationsAgentChat()
                .permissionPolicy()
                .retrieve(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allow_all\":false,\"preset\":\"default\",\"tools\":[{\"action\":\"deny\",\"tool\":\"sample\"}]}");
        mock.client
                .devWorkstationsAgentChat()
                .permissionPolicy()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdatePermissionPolicyRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy"),
                mock.requests);
    }

    @Test
    void resetSession() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsAgentChat()
                .permissionPolicy()
                .resetSession(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy/reset-session"),
                mock.requests);
    }
}
