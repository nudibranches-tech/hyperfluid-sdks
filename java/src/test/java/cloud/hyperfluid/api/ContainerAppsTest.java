// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ContainerAppsTest {

    @Test
    void listCaasResourceTiers() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"tiers\":[{\"bonus_cpu_millis\":-9007199254740993,\"cpu_limit_millis\":-9007199254740993,\"cpu_request_millis\":9007199254740993,\"entitlement_cpu_millis\":9007199254740993,\"memory\":\"sample\",\"tier\":\"nano\"}]}");
        mock.client.containerApps().listCaasResourceTiers();
        assertEquals(List.of("GET /api/v1/caas/resource-tiers"), mock.requests);
    }

    @Test
    void testOciLogin() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"ok\":true}");
        mock.client
                .containerApps()
                .testOciLogin(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.TestOciLoginRequestBody.class,
                                "{\"password\":\"sample\",\"registry_url\":\"sample\",\"username\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/test-oci-login"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"desired_replicas\":-2147483648,\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"ram_mib\":-2147483648,\"replicas\":-2147483648,\"slug\":\"sample\",\"storage_gib\":-123456789,\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"updated_ready_replicas\":123456789,\"updated_replicas\":-2147483648,\"vcpu_millis\":-123456789}");
        mock.client
                .containerApps()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"available_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"desired_replicas\":-2147483648,\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"ram_mib\":-2147483648,\"replicas\":-2147483648,\"slug\":\"sample\",\"storage_gib\":-123456789,\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"updated_ready_replicas\":123456789,\"updated_replicas\":-2147483648,\"vcpu_millis\":-123456789}");
        mock.client
                .containerApps()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PatchContainerAppRequestBody.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void retrieveCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bucket_refs\":[{\"bucket_name\":\"sample\",\"env_var_name\":\"sample\",\"field\":\"accessKeyId\"}],\"custom_domains\":[{\"fqdn\":\"sample\",\"tls_mode\":\"sample\"}],\"enabled\":true,\"env\":[{\"name\":\"sample\",\"value\":\"sample\"}],\"expose_to_internet\":false,\"file_mounts\":[{\"mount_path\":\"sample\",\"source\":{\"type\":\"Inline\",\"content\":\"sample\"}}],\"image_pull_secrets\":[\"sample\"],\"image_repository\":\"sample\",\"image_tag\":\"sample\",\"persistence\":[{\"mount_path\":\"sample\",\"name\":\"sample\",\"size\":\"sample\"}],\"ports\":[{\"container_port\":2147483647,\"primary\":true,\"protocol\":\"UDP\"}],\"replicas\":123456789,\"resource_mode\":\"manual\",\"resource_version\":\"sample\",\"secret_refs\":[{\"env_var_name\":\"sample\",\"secret_name\":\"sample\"}],\"tag_is_floating\":true}");
        mock.client
                .containerApps()
                .retrieveCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void deleteCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .containerApps()
                .deleteCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void updateCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .containerApps()
                .updateCrd(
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
    void crdRestart() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .containerApps()
                .crdRestart(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd/restart"),
                mock.requests);
    }

    @Test
    void listLogs() throws Exception {
        PerseidMock mock = new PerseidMock(200, "text/event-stream", "data: sample\n\n");
        try (var stream =
                mock.client
                        .containerApps()
                        .listLogs(
                                java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                java.util.UUID.fromString(
                                        "3fa85f64-5717-4562-b3fc-2c963f66afa6"))) {
            stream.forEach(event -> {});
        }
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"),
                mock.requests);
    }

    @Test
    void listPods() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"image\":\"sample\",\"name\":\"sample\",\"phase\":\"sample\",\"ready\":false,\"restarts\":2147483647}]");
        mock.client
                .containerApps()
                .listPods(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/pods"),
                mock.requests);
    }

    @Test
    void listPodLogs() throws Exception {
        PerseidMock mock = new PerseidMock(200, "text/event-stream", "data: sample\n\n");
        try (var stream =
                mock.client
                        .containerApps()
                        .listPodLogs(
                                java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                "pod_name")) {
            stream.forEach(event -> {});
        }
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/pods/pod_name/logs"),
                mock.requests);
    }

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"available_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"desired_replicas\":-2147483648,\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"ram_mib\":-2147483648,\"replicas\":-2147483648,\"slug\":\"sample\",\"storage_gib\":-123456789,\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"updated_ready_replicas\":123456789,\"updated_replicas\":-2147483648,\"vcpu_millis\":-123456789}]");
        mock.client
                .containerApps()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps"),
                mock.requests);
    }

    @Test
    void createCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .containerApps()
                .createCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateContainerAppCrdRequestBody.class,
                                "{\"enabled\":false,\"image_repository\":\"sample\",\"image_tag\":\"sample\",\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/crd"),
                mock.requests);
    }

    @Test
    void testImagePull() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"ok\":true}");
        mock.client
                .containerApps()
                .testImagePull(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.TestImagePullRequestBody.class,
                                "{\"image_repository\":\"sample\",\"image_tag\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/test-image-pull"),
                mock.requests);
    }
}
