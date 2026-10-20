// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class RegistryViewsProjectsImagesTest {

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .registryViews()
                .projects()
                .images()
                .delete(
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
    void deleteManifest() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .registryViews()
                .projects()
                .images()
                .deleteManifest(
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
    void retrieveScan() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"counts\":{\"critical\":-123456789,\"high\":-2147483648,\"low\":2147483647,\"medium\":2147483647,\"unknown\":-2147483648},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"digest\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"registry_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"repository\":\"sample\",\"status\":\"succeeded\",\"trigger\":\"push\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .registryViews()
                .projects()
                .images()
                .retrieveScan(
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
    void scan() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"counts\":{\"critical\":-123456789,\"high\":-2147483648,\"low\":2147483647,\"medium\":2147483647,\"unknown\":-2147483648},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"digest\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"registry_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"repository\":\"sample\",\"status\":\"succeeded\",\"trigger\":\"push\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .registryViews()
                .projects()
                .images()
                .scan(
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
    void listTags() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"repository\":\"sample\",\"tags\":[{\"digest\":\"sample\",\"size_bytes\":9007199254740993,\"tag\":\"sample\"}]}");
        mock.client
                .registryViews()
                .projects()
                .images()
                .listTags(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "image");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/tags"),
                mock.requests);
    }
}
