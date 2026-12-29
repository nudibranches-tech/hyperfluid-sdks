// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CodeSessionsTest {

    @Test
    void codeListOrganizationSessions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"access\":{\"can_delete\":false,\"can_fork\":false,\"can_manage\":true,\"can_prompt\":true,\"can_read_transcript\":false},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"is_owner\":true,\"last_activity_at\":\"2023-12-31T23:59:59.999-05:30\",\"name\":\"sample\",\"owner\":{\"kind\":\"user\",\"name\":\"sample\"},\"permission_mode\":\"auto\",\"phase\":\"suspended\",\"purpose\":\"automated\",\"repositories\":[{\"cloned\":true,\"name\":\"sample\",\"provider\":\"gitlab\",\"url\":\"sample\"}],\"suspended\":false,\"title\":\"sample\",\"title_source\":\"agent\",\"visibility\":\"team_view\"}]");
        mock.client
                .code()
                .sessions()
                .codeListOrganizationSessions(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions"),
                mock.requests);
    }

    @Test
    void codeListSessions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"access\":{\"can_delete\":false,\"can_fork\":false,\"can_manage\":true,\"can_prompt\":true,\"can_read_transcript\":false},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"is_owner\":true,\"last_activity_at\":\"2023-12-31T23:59:59.999-05:30\",\"name\":\"sample\",\"owner\":{\"kind\":\"user\",\"name\":\"sample\"},\"permission_mode\":\"auto\",\"phase\":\"suspended\",\"purpose\":\"automated\",\"repositories\":[{\"cloned\":true,\"name\":\"sample\",\"provider\":\"gitlab\",\"url\":\"sample\"}],\"suspended\":false,\"title\":\"sample\",\"title_source\":\"agent\",\"visibility\":\"team_view\"}]");
        mock.client
                .code()
                .sessions()
                .codeListSessions(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"access\":{\"can_delete\":false,\"can_fork\":false,\"can_manage\":false,\"can_prompt\":false,\"can_read_transcript\":false},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_owner\":false,\"last_activity_at\":\"2023-12-31T23:59:59.999-05:30\",\"name\":\"sample\",\"owner\":{\"kind\":\"service_account\",\"name\":\"sample\"},\"permission_mode\":\"ask\",\"phase\":\"terminating\",\"purpose\":\"automated\",\"repositories\":[{\"cloned\":false,\"name\":\"sample\",\"provider\":\"github\",\"url\":\"sample\"}],\"suspended\":true,\"title\":\"sample\",\"title_source\":\"agent\",\"visibility\":\"team_view\",\"failed_prompts\":9007199254740993,\"queued_prompts\":-9007199254740993,\"retry_pending\":true}");
        mock.client
                .code()
                .sessions()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateCodeSessionRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"access\":{\"can_delete\":false,\"can_fork\":false,\"can_manage\":false,\"can_prompt\":false,\"can_read_transcript\":false},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_owner\":false,\"last_activity_at\":\"2023-12-31T23:59:59.999-05:30\",\"name\":\"sample\",\"owner\":{\"kind\":\"service_account\",\"name\":\"sample\"},\"permission_mode\":\"ask\",\"phase\":\"terminating\",\"purpose\":\"automated\",\"repositories\":[{\"cloned\":false,\"name\":\"sample\",\"provider\":\"github\",\"url\":\"sample\"}],\"suspended\":true,\"title\":\"sample\",\"title_source\":\"agent\",\"visibility\":\"team_view\",\"failed_prompts\":9007199254740993,\"queued_prompts\":-9007199254740993,\"retry_pending\":true}");
        mock.client
                .code()
                .sessions()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .code()
                .sessions()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"access\":{\"can_delete\":false,\"can_fork\":false,\"can_manage\":false,\"can_prompt\":false,\"can_read_transcript\":false},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_owner\":false,\"last_activity_at\":\"2023-12-31T23:59:59.999-05:30\",\"name\":\"sample\",\"owner\":{\"kind\":\"service_account\",\"name\":\"sample\"},\"permission_mode\":\"ask\",\"phase\":\"terminating\",\"purpose\":\"automated\",\"repositories\":[{\"cloned\":false,\"name\":\"sample\",\"provider\":\"github\",\"url\":\"sample\"}],\"suspended\":true,\"title\":\"sample\",\"title_source\":\"agent\",\"visibility\":\"team_view\",\"failed_prompts\":9007199254740993,\"queued_prompts\":-9007199254740993,\"retry_pending\":true}");
        mock.client
                .code()
                .sessions()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateCodeSessionRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void abort() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{}");
        mock.client
                .code()
                .sessions()
                .abort(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/abort"),
                mock.requests);
    }

    @Test
    void listAgents() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"description\":\"sample\",\"mode\":\"sample\",\"name\":\"sample\"}]");
        mock.client
                .code()
                .sessions()
                .listAgents(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/agents"),
                mock.requests);
    }

    @Test
    void listChanges() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"diff\":\"sample\",\"files\":[{\"additions\":-9007199254740993,\"deletions\":-9007199254740993,\"path\":\"sample\",\"status\":\"sample\"}]}");
        mock.client
                .code()
                .sessions()
                .listChanges(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/changes"),
                mock.requests);
    }

    @Test
    void listCommands() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"kind\":\"command\",\"name\":\"sample\",\"source\":\"sample\"}]");
        mock.client
                .code()
                .sessions()
                .listCommands(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/commands"),
                mock.requests);
    }

    @Test
    void compact() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .code()
                .sessions()
                .compact(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/compact"),
                mock.requests);
    }

    @Test
    void retrieveContext() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"cache_read\":-9007199254740993,\"cache_write\":9007199254740993,\"input\":9007199254740993,\"output\":-9007199254740993,\"reasoning\":9007199254740993,\"used_tokens\":-9007199254740993}");
        mock.client
                .code()
                .sessions()
                .retrieveContext(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/context"),
                mock.requests);
    }

    @Test
    void fork() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"access\":{\"can_delete\":false,\"can_fork\":false,\"can_manage\":false,\"can_prompt\":false,\"can_read_transcript\":false},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_owner\":false,\"last_activity_at\":\"2023-12-31T23:59:59.999-05:30\",\"name\":\"sample\",\"owner\":{\"kind\":\"service_account\",\"name\":\"sample\"},\"permission_mode\":\"ask\",\"phase\":\"terminating\",\"purpose\":\"automated\",\"repositories\":[{\"cloned\":false,\"name\":\"sample\",\"provider\":\"github\",\"url\":\"sample\"}],\"suspended\":true,\"title\":\"sample\",\"title_source\":\"agent\",\"visibility\":\"team_view\",\"failed_prompts\":9007199254740993,\"queued_prompts\":-9007199254740993,\"retry_pending\":true}");
        mock.client
                .code()
                .sessions()
                .fork(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ForkCodeSessionRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/fork"),
                mock.requests);
    }

    @Test
    void retrieveNetwork() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"always_allowed\":[\"platform_api\"],\"blocked\":[{\"count\":-9007199254740993,\"destination\":\"sample\",\"last_seen\":\"2023-12-31T23:59:59.999-05:30\"}],\"blocked_available\":false,\"lists\":[\"sample\"],\"window_secs\":9007199254740993}");
        mock.client
                .code()
                .sessions()
                .retrieveNetwork(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/network"),
                mock.requests);
    }

    @Test
    void listPorts() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"ports\":[{\"declared\":false,\"detected\":false,\"port\":2147483647}],\"skipped\":[{\"port\":-123456789,\"reason\":\"sample\"}]}");
        mock.client
                .code()
                .sessions()
                .listPorts(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/ports"),
                mock.requests);
    }

    @Test
    void updatePreviewAuthorize() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{}");
        mock.client
                .code()
                .sessions()
                .updatePreviewAuthorize(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        1);
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview-authorize/1"),
                mock.requests);
    }

    @Test
    void pullRequest() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"branch\":\"sample\",\"repository\":\"sample\",\"url\":\"sample\"}");
        mock.client
                .code()
                .sessions()
                .pullRequest(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CodePullRequestRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/pull-request"),
                mock.requests);
    }

    @Test
    void listResources() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"measured_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .code()
                .sessions()
                .listResources(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/resources"),
                mock.requests);
    }

    @Test
    void retry() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"access\":{\"can_delete\":false,\"can_fork\":false,\"can_manage\":false,\"can_prompt\":false,\"can_read_transcript\":false},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_owner\":false,\"last_activity_at\":\"2023-12-31T23:59:59.999-05:30\",\"name\":\"sample\",\"owner\":{\"kind\":\"service_account\",\"name\":\"sample\"},\"permission_mode\":\"ask\",\"phase\":\"terminating\",\"purpose\":\"automated\",\"repositories\":[{\"cloned\":false,\"name\":\"sample\",\"provider\":\"github\",\"url\":\"sample\"}],\"suspended\":true,\"title\":\"sample\",\"title_source\":\"agent\",\"visibility\":\"team_view\",\"failed_prompts\":9007199254740993,\"queued_prompts\":-9007199254740993,\"retry_pending\":true}");
        mock.client
                .code()
                .sessions()
                .retry(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry"),
                mock.requests);
    }

    @Test
    void retrieveShellOutput() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"cursor\":-9007199254740993,\"output\":\"sample\",\"skipped\":false}");
        mock.client
                .code()
                .sessions()
                .retrieveShellOutput(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "command_id");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/shell/command_id/output"),
                mock.requests);
    }
}
