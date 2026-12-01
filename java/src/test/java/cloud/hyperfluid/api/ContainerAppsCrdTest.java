// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ContainerAppsCrdTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bucket_refs\":[{\"bucket_name\":\"sample\",\"env_var_name\":\"sample\",\"field\":\"bucket\"}],\"custom_domains\":[{\"fqdn\":\"sample\",\"tls_mode\":\"sample\"}],\"enabled\":true,\"env\":[{\"name\":\"sample\",\"value\":\"sample\"}],\"expose_to_internet\":false,\"file_mounts\":[{\"mount_path\":\"sample\",\"source\":{\"type\":\"Inline\",\"content\":\"sample\"}}],\"image_pull_secrets\":[\"sample\"],\"image_repository\":\"sample\",\"image_tag\":\"sample\",\"persistence\":[{\"access\":\"perReplica\",\"mount_path\":\"sample\",\"name\":\"sample\",\"size\":\"sample\"}],\"ports\":[{\"container_port\":2147483647,\"primary\":true,\"protocol\":\"SCTP\"}],\"replicas\":-2147483648,\"resource_mode\":\"advisory\",\"resource_version\":\"sample\",\"secret_refs\":[{\"env_var_name\":\"sample\",\"secret_name\":\"sample\"}],\"tag_is_floating\":true}");
        mock.client
                .containerApps()
                .crd()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .containerApps()
                .crd()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .containerApps()
                .crd()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PatchContainerAppCrdRequestBody.class,
                                "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void restart() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .containerApps()
                .crd()
                .restart(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd/restart"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .containerApps()
                .crd()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateContainerAppCrdRequestBody.class,
                                "{\"enabled\":true,\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/crd"),
                mock.requests);
    }
}
