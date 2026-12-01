// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsAgentChatSessionsMessagesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"completed\":false,\"content\":\"sample\",\"created_at\":\"sample\",\"id\":\"sample\",\"parts\":[{\"kind\":\"text\",\"text\":\"sample\"}],\"role\":\"assistant\",\"session_id\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .sessions()
                .messages()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "sid");
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsAgentChat()
                .sessions()
                .messages()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "sid",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PostMessageRequest.class,
                                "{\"content\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages"),
                mock.requests);
    }

    @Test
    void retrievePartContent() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        assertEquals(
                "sample",
                new String(
                        mock.client
                                .devWorkstationsAgentChat()
                                .sessions()
                                .messages()
                                .retrievePartContent(
                                        java.util.UUID.fromString(
                                                "3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                        "sid",
                                        "mid",
                                        "pid")
                                .bytes(),
                        java.nio.charset.StandardCharsets.UTF_8));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages/mid/parts/pid/content"),
                mock.requests);
    }
}
