// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class RegistryViewsTest {

    @Test
    void retrieveOrganizationHarborRegistryCatalog() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"repositories\":[{\"harbor\":\"sample\",\"image\":\"sample\",\"project\":\"sample\",\"repository\":\"sample\"}]}");
        mock.client
                .registryViews()
                .retrieveOrganizationHarborRegistryCatalog(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/catalog"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationHarborRegistry() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"schedule\":\"sample\",\"suspended\":true}");
        mock.client
                .registryViews()
                .retrieveOrganizationHarborRegistry(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/gc"),
                mock.requests);
    }

    @Test
    void registryOrganizationHarbor() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .registryViews()
                .registryOrganizationHarbor(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/gc"),
                mock.requests);
    }

    @Test
    void deleteOrganizationHarborRegistryProjectImage() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .registryViews()
                .deleteOrganizationHarborRegistryProjectImage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "image");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image"),
                mock.requests);
    }

    @Test
    void deleteOrganizationHarborRegistryProjectImageManifest() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .registryViews()
                .deleteOrganizationHarborRegistryProjectImageManifest(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "image",
                        "digest");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/manifests/digest"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationHarborRegistryProjectImageScan() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"counts\":{\"critical\":-123456789,\"high\":-2147483648,\"low\":2147483647,\"medium\":2147483647,\"unknown\":-2147483648},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"digest\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"registry_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"repository\":\"sample\",\"status\":\"succeeded\",\"trigger\":\"push\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .registryViews()
                .retrieveOrganizationHarborRegistryProjectImageScan(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "image");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/scan"),
                mock.requests);
    }

    @Test
    void scanOrganizationHarborRegistryProjectImage() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"counts\":{\"critical\":-123456789,\"high\":-2147483648,\"low\":2147483647,\"medium\":2147483647,\"unknown\":-2147483648},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"digest\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"registry_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"repository\":\"sample\",\"status\":\"succeeded\",\"trigger\":\"push\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .registryViews()
                .scanOrganizationHarborRegistryProjectImage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "image");
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/scan"),
                mock.requests);
    }

    @Test
    void listOrganizationHarborRegistryProjectImageTags() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"repository\":\"sample\",\"tags\":[{\"digest\":\"sample\",\"size_bytes\":9007199254740993,\"tag\":\"sample\"}]}");
        mock.client
                .registryViews()
                .listOrganizationHarborRegistryProjectImageTags(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "image");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/tags"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationHarborRegistryUsage() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approximate_size_bytes\":-9007199254740993,\"byte_usage_pending\":true,\"projects\":[{\"approximate_size_bytes\":9007199254740993,\"project\":\"sample\",\"repository_count\":9007199254740993,\"tag_count\":-9007199254740993}],\"repository_count\":-9007199254740993,\"tag_count\":9007199254740993}");
        mock.client
                .registryViews()
                .retrieveOrganizationHarborRegistryUsage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/usage"),
                mock.requests);
    }
}
