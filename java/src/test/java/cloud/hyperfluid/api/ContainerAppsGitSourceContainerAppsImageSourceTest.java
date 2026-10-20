// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ContainerAppsGitSourceContainerAppsImageSourceTest {

    @Test
    void check() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"requested_at\":\"sample\"}");
        mock.client
                .containerAppsGitSource()
                .containerApps()
                .imageSource()
                .check(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/check"),
                mock.requests);
    }

    @Test
    void detach() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .containerAppsGitSource()
                .containerApps()
                .imageSource()
                .detach(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.DetachImageSourceRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/detach"),
                mock.requests);
    }

    @Test
    void sync() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"requested_at\":\"sample\"}");
        mock.client
                .containerAppsGitSource()
                .containerApps()
                .imageSource()
                .sync(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SyncImageSourceRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/sync"),
                mock.requests);
    }

    @Test
    void listSyncs() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"attempts\":-123456789,\"first_seen_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"no_change\",\"last_seen_at\":\"2023-12-31T23:59:59.999-05:30\"}]}");
        mock.client
                .containerAppsGitSource()
                .containerApps()
                .imageSource()
                .listSyncs(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/syncs"),
                mock.requests);
    }
}
