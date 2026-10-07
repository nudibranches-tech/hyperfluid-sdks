// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class GitHubRunnersTest {

    @Test
    void listOrganizationGithubConnections() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"base_url\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"sample\",\"name\":\"sample\"}]");
        mock.client
                .gitHubRunners()
                .listOrganizationGithubConnections(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections"),
                mock.requests);
    }

    @Test
    void createOrganizationGithubConnection() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"base_url\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"sample\",\"name\":\"sample\"}");
        mock.client
                .gitHubRunners()
                .createOrganizationGithubConnection(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateGithubConnectionRequest.class,
                                "{\"credential\":{\"kind\":\"pat\",\"token\":\"sample\"},\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections"),
                mock.requests);
    }

    @Test
    void updateOrganizationGithubConnection() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"base_url\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"kind\":\"sample\",\"name\":\"sample\"}");
        mock.client
                .gitHubRunners()
                .updateOrganizationGithubConnection(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateGithubConnectionRequest.class,
                                "{\"credential\":{\"kind\":\"pat\",\"token\":\"sample\"}}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name"),
                mock.requests);
    }

    @Test
    void deleteOrganizationGithubConnection() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .gitHubRunners()
                .deleteOrganizationGithubConnection(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name"),
                mock.requests);
    }

    @Test
    void listOrganizationGithubConnectionTargets() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"can_manage_runners\":false,\"kind\":\"user\",\"login\":\"sample\"}]");
        mock.client
                .gitHubRunners()
                .listOrganizationGithubConnectionTargets(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name/targets"),
                mock.requests);
    }

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"connection\":\"sample\",\"egress_mode\":\"allowlist\",\"flavor\":{\"kind\":\"s\"},\"github_config_url\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"max_runners\":-123456789,\"min_runners\":123456789,\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"resources\":{\"dind_cpu\":\"sample\",\"dind_memory\":\"sample\",\"disk\":\"sample\",\"runner_cpu\":\"sample\",\"runner_memory\":\"sample\"},\"status\":{\"current_runners\":-2147483648,\"failed_runners\":123456789,\"pending_runners\":-2147483648,\"running_runners\":-2147483648}}]");
        mock.client
                .gitHubRunners()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"connection\":\"sample\",\"egress_mode\":\"allowlist\",\"flavor\":{\"kind\":\"s\"},\"github_config_url\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"max_runners\":-123456789,\"min_runners\":123456789,\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"resources\":{\"dind_cpu\":\"sample\",\"dind_memory\":\"sample\",\"disk\":\"sample\",\"runner_cpu\":\"sample\",\"runner_memory\":\"sample\"},\"status\":{\"current_runners\":-2147483648,\"failed_runners\":123456789,\"pending_runners\":-2147483648,\"running_runners\":-2147483648}}");
        mock.client
                .gitHubRunners()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateGithubRunnerRequest.class,
                                "{\"connection\":\"sample\",\"name\":\"sample\",\"scope\":{\"kind\":\"org\",\"login\":\"sample\"}}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"connection\":\"sample\",\"egress_mode\":\"allowlist\",\"flavor\":{\"kind\":\"s\"},\"github_config_url\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"max_runners\":-123456789,\"min_runners\":123456789,\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"resources\":{\"dind_cpu\":\"sample\",\"dind_memory\":\"sample\",\"disk\":\"sample\",\"runner_cpu\":\"sample\",\"runner_memory\":\"sample\"},\"status\":{\"current_runners\":-2147483648,\"failed_runners\":123456789,\"pending_runners\":-2147483648,\"running_runners\":-2147483648}}");
        mock.client
                .gitHubRunners()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .gitHubRunners()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"connection\":\"sample\",\"egress_mode\":\"allowlist\",\"flavor\":{\"kind\":\"s\"},\"github_config_url\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"max_runners\":-123456789,\"min_runners\":123456789,\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"resources\":{\"dind_cpu\":\"sample\",\"dind_memory\":\"sample\",\"disk\":\"sample\",\"runner_cpu\":\"sample\",\"runner_memory\":\"sample\"},\"status\":{\"current_runners\":-2147483648,\"failed_runners\":123456789,\"pending_runners\":-2147483648,\"running_runners\":-2147483648}}");
        mock.client
                .gitHubRunners()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateGithubRunnerRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name"),
                mock.requests);
    }
}
