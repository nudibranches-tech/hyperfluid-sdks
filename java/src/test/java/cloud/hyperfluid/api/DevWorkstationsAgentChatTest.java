// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsAgentChatTest {

    @Test
    void listDevWorkstationAgentCatalog() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"default_system_prompt\":\"sample\",\"description\":\"sample\",\"id\":\"sample\",\"layout\":\"sample\",\"name\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .listDevWorkstationAgentCatalog(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/catalog"),
                mock.requests);
    }

    @Test
    void listDevWorkstationAgentFiles() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "[{\"name\":\"sample\",\"path\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .listDevWorkstationAgentFiles(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/files"),
                mock.requests);
    }

    @Test
    void listDevWorkstationAgentModels() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"id\":\"sample\",\"label\":\"sample\",\"provider\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .listDevWorkstationAgentModels(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/models"),
                mock.requests);
    }

    @Test
    void listDevWorkstationAgentModes() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"description\":\"sample\",\"mode\":\"sample\",\"name\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .listDevWorkstationAgentModes(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/modes"),
                mock.requests);
    }

    @Test
    void retrieveDevWorkstationAgentPermissionPolicy() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allow_all\":false,\"preset\":\"default\",\"tools\":[{\"action\":\"deny\",\"tool\":\"sample\"}]}");
        mock.client
                .devWorkstationsAgentChat()
                .retrieveDevWorkstationAgentPermissionPolicy(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy"),
                mock.requests);
    }

    @Test
    void updateDevWorkstationAgentPermissionPolicy() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allow_all\":false,\"preset\":\"default\",\"tools\":[{\"action\":\"deny\",\"tool\":\"sample\"}]}");
        mock.client
                .devWorkstationsAgentChat()
                .updateDevWorkstationAgentPermissionPolicy(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdatePermissionPolicyRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy"),
                mock.requests);
    }

    @Test
    void agentPermissionPolicyResetSessionDevWorkstation() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsAgentChat()
                .agentPermissionPolicyResetSessionDevWorkstation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy/reset-session"),
                mock.requests);
    }

    @Test
    void listDevWorkstationAgentPermissions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"action\":\"sample\",\"id\":\"sample\",\"resources\":[\"sample\"],\"session_id\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .listDevWorkstationAgentPermissions(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permissions"),
                mock.requests);
    }

    @Test
    void listDevWorkstationAgentQuestions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"id\":\"sample\",\"questions\":[{\"custom\":false,\"header\":\"sample\",\"multiple\":true,\"options\":[{\"description\":\"sample\",\"label\":\"sample\"}],\"question\":\"sample\"}],\"session_id\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .listDevWorkstationAgentQuestions(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions"),
                mock.requests);
    }

    @Test
    void rejectDevWorkstationAgentQuestion() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsAgentChat()
                .rejectDevWorkstationAgentQuestion(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "rid");
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reject"),
                mock.requests);
    }

    @Test
    void replyDevWorkstationAgentQuestion() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsAgentChat()
                .replyDevWorkstationAgentQuestion(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "rid",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.QuestionReplyRequest.class,
                                "{\"answers\":[[\"sample\"]]}"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reply"),
                mock.requests);
    }

    @Test
    void listDevWorkstationAgentSessions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"sample\",\"id\":\"sample\",\"title\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .listDevWorkstationAgentSessions(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions"),
                mock.requests);
    }

    @Test
    void createDevWorkstationAgentSession() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"catalog_id\":\"sample\",\"id\":\"sample\"}");
        mock.client
                .devWorkstationsAgentChat()
                .createDevWorkstationAgentSession(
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
    void deleteDevWorkstationAgentSession() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsAgentChat()
                .deleteDevWorkstationAgentSession(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "sid");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid"),
                mock.requests);
    }

    @Test
    void abortDevWorkstationAgentSession() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsAgentChat()
                .abortDevWorkstationAgentSession(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "sid");
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/abort"),
                mock.requests);
    }

    @Test
    void compactDevWorkstationAgentSession() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsAgentChat()
                .compactDevWorkstationAgentSession(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "sid");
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/compact"),
                mock.requests);
    }

    @Test
    void listDevWorkstationAgentSessionMessages() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"completed\":false,\"content\":\"sample\",\"created_at\":\"sample\",\"id\":\"sample\",\"parts\":[{\"kind\":\"text\",\"text\":\"sample\"}],\"role\":\"user\",\"session_id\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .listDevWorkstationAgentSessionMessages(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "sid");
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages"),
                mock.requests);
    }

    @Test
    void createDevWorkstationAgentSessionMessage() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsAgentChat()
                .createDevWorkstationAgentSessionMessage(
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
    void retrieveDevWorkstationAgentSessionMessagePartContent() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        mock.client
                .devWorkstationsAgentChat()
                .retrieveDevWorkstationAgentSessionMessagePartContent(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "sid",
                        "mid",
                        "pid");
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages/mid/parts/pid/content"),
                mock.requests);
    }

    @Test
    void replyDevWorkstationAgentSessionPermission() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsAgentChat()
                .replyDevWorkstationAgentSessionPermission(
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

    @Test
    void listDevWorkstationAgentWorkspaces() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"branches\":[\"sample\"],\"current_branch\":\"sample\",\"worktrees\":[{\"branch\":\"sample\",\"is_main\":false,\"path\":\"sample\"}]}");
        mock.client
                .devWorkstationsAgentChat()
                .listDevWorkstationAgentWorkspaces(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces"),
                mock.requests);
    }

    @Test
    void agentWorkspacesPrepareDevWorkstation() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"branch\":\"sample\",\"directory\":\"sample\",\"repo\":\"sample\",\"worktree\":true}");
        mock.client
                .devWorkstationsAgentChat()
                .agentWorkspacesPrepareDevWorkstation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SessionWorkspaceRequest.class,
                                "{\"mode\":\"branch\",\"repo\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces/prepare"),
                mock.requests);
    }
}
