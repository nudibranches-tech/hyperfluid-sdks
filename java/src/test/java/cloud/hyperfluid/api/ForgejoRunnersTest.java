// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ForgejoRunnersTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"allowlists\":[\"sample\"],\"extra_egress_fqdns\":[\"sample\"],\"flavor\":{\"kind\":\"s\"},\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"replicas\":2147483647,\"resources\":{\"dind_cpu\":\"sample\",\"dind_memory\":\"sample\",\"disk\":\"sample\",\"runner_cpu\":\"sample\",\"runner_memory\":\"sample\"},\"status\":{\"effective_egress_fqdns\":[\"sample\"],\"registered\":true,\"unresolved_allowlists\":[\"sample\"]}}]");
        mock.client
                .forgejoRunners()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/forgejo-runners"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allowlists\":[\"sample\"],\"extra_egress_fqdns\":[\"sample\"],\"flavor\":{\"kind\":\"s\"},\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"replicas\":2147483647,\"resources\":{\"dind_cpu\":\"sample\",\"dind_memory\":\"sample\",\"disk\":\"sample\",\"runner_cpu\":\"sample\",\"runner_memory\":\"sample\"},\"status\":{\"effective_egress_fqdns\":[\"sample\"],\"registered\":true,\"unresolved_allowlists\":[\"sample\"]}}");
        mock.client
                .forgejoRunners()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateForgejoRunnerRequest.class,
                                "{\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/forgejo-runners"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allowlists\":[\"sample\"],\"extra_egress_fqdns\":[\"sample\"],\"flavor\":{\"kind\":\"s\"},\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"replicas\":2147483647,\"resources\":{\"dind_cpu\":\"sample\",\"dind_memory\":\"sample\",\"disk\":\"sample\",\"runner_cpu\":\"sample\",\"runner_memory\":\"sample\"},\"status\":{\"effective_egress_fqdns\":[\"sample\"],\"registered\":true,\"unresolved_allowlists\":[\"sample\"]}}");
        mock.client
                .forgejoRunners()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/forgejo-runners/name"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .forgejoRunners()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/forgejo-runners/name"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allowlists\":[\"sample\"],\"extra_egress_fqdns\":[\"sample\"],\"flavor\":{\"kind\":\"s\"},\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"replicas\":2147483647,\"resources\":{\"dind_cpu\":\"sample\",\"dind_memory\":\"sample\",\"disk\":\"sample\",\"runner_cpu\":\"sample\",\"runner_memory\":\"sample\"},\"status\":{\"effective_egress_fqdns\":[\"sample\"],\"registered\":true,\"unresolved_allowlists\":[\"sample\"]}}");
        mock.client
                .forgejoRunners()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateForgejoRunnerRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/forgejo-runners/name"),
                mock.requests);
    }
}
