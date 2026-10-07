// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsGitOpsTest {

    @Test
    void listDevWorkstationAgentGitBranches() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"branches\":[\"sample\"],\"current\":\"sample\"}");
        mock.client
                .devWorkstationsGitOps()
                .listDevWorkstationAgentGitBranches(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/branches"),
                mock.requests);
    }

    @Test
    void agentGitCheckoutDevWorkstation() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"branches\":[\"sample\"],\"current\":\"sample\"}");
        mock.client
                .devWorkstationsGitOps()
                .agentGitCheckoutDevWorkstation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CheckoutRequest.class,
                                "{\"branch\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/checkout"),
                mock.requests);
    }

    @Test
    void agentGitCommitDevWorkstation() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"sha\":\"sample\"}");
        mock.client
                .devWorkstationsGitOps()
                .agentGitCommitDevWorkstation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CommitRequest.class,
                                "{\"message\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/commit"),
                mock.requests);
    }

    @Test
    void retrieveDevWorkstationAgentGitDiff() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"clean\":false,\"diff\":\"sample\",\"files\":[{\"path\":\"sample\",\"status\":\"sample\"}]}");
        mock.client
                .devWorkstationsGitOps()
                .retrieveDevWorkstationAgentGitDiff(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/diff"),
                mock.requests);
    }

    @Test
    void agentGitDiscardDevWorkstation() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsGitOps()
                .agentGitDiscardDevWorkstation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.DiscardRequest.class,
                                "{\"path\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/discard"),
                mock.requests);
    }

    @Test
    void agentGitDevWorkstation() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"branch\":\"sample\",\"state\":\"sample\",\"url\":\"sample\"}");
        mock.client
                .devWorkstationsGitOps()
                .agentGitDevWorkstation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PrRequest.class, "{\"title\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/pr"),
                mock.requests);
    }

    @Test
    void listDevWorkstationAgentGitPrs() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"checks\":\"failure\",\"from_workstation\":true,\"head_ref\":\"sample\",\"number\":9007199254740993,\"state\":\"sample\",\"title\":\"sample\",\"url\":\"sample\"}]");
        mock.client
                .devWorkstationsGitOps()
                .listDevWorkstationAgentGitPrs(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/prs"),
                mock.requests);
    }

    @Test
    void listDevWorkstationAgentGitRepos() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"branch\":\"sample\",\"cloned\":true,\"dir\":\"sample\",\"dirty\":true,\"is_primary\":true,\"url\":\"sample\"}]");
        mock.client
                .devWorkstationsGitOps()
                .listDevWorkstationAgentGitRepos(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/repos"),
                mock.requests);
    }
}
