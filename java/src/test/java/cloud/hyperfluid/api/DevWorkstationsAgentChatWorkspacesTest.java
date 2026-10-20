// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsAgentChatWorkspacesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"branches\":[\"sample\"],\"current_branch\":\"sample\",\"worktrees\":[{\"branch\":\"sample\",\"is_main\":false,\"path\":\"sample\"}]}");
        mock.client
                .devWorkstationsAgentChat()
                .workspaces()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces"),
                mock.requests);
    }

    @Test
    void prepare() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"branch\":\"sample\",\"directory\":\"sample\",\"repo\":\"sample\",\"worktree\":true}");
        mock.client
                .devWorkstationsAgentChat()
                .workspaces()
                .prepare(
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
