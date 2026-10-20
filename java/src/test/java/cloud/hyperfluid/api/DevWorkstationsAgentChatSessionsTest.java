// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsAgentChatSessionsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"sample\",\"id\":\"sample\",\"title\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .sessions()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"catalog_id\":\"sample\",\"id\":\"sample\"}");
        mock.client
                .devWorkstationsAgentChat()
                .sessions()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateSessionRequest.class,
                                "{\"catalog_id\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsAgentChat()
                .sessions()
                .delete(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "sid");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid"),
                mock.requests);
    }

    @Test
    void abort() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsAgentChat()
                .sessions()
                .abort(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "sid");
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/abort"),
                mock.requests);
    }

    @Test
    void compact() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsAgentChat()
                .sessions()
                .compact(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "sid");
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/compact"),
                mock.requests);
    }

    @Test
    void replyPermission() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsAgentChat()
                .sessions()
                .replyPermission(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "sid",
                        "rid",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PermissionReplyRequest.class,
                                "{\"reply\":\"once\"}"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/permissions/rid/reply"),
                mock.requests);
    }
}
