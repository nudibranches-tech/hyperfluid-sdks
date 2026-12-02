// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class HelmConversionRunsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"branch\":\"sample\",\"bundle_accepted\":true,\"chart_path\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"deliver\":false,\"engine\":\"local\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"output_dir\":\"sample\",\"ref\":\"sample\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"cancelled\"}]");
        mock.client
                .helmConversion()
                .runs()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"branch\":\"sample\",\"bundle_accepted\":true,\"chart_path\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"deliver\":false,\"engine\":\"local\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"output_dir\":\"sample\",\"ref\":\"sample\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"cancelled\"}");
        mock.client
                .helmConversion()
                .runs()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.StartHelmConversionRunRequest.class,
                                "{\"chart_path\":\"sample\",\"engine\":\"claudeCode\",\"repository_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"branch\":\"sample\",\"bundle_accepted\":true,\"chart_path\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"deliver\":false,\"engine\":\"local\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"output_dir\":\"sample\",\"ref\":\"sample\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"cancelled\"}");
        mock.client
                .helmConversion()
                .runs()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void cancel() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"branch\":\"sample\",\"bundle_accepted\":true,\"chart_path\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"deliver\":false,\"engine\":\"local\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"output_dir\":\"sample\",\"ref\":\"sample\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"cancelled\"}");
        mock.client
                .helmConversion()
                .runs()
                .cancel(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel"),
                mock.requests);
    }

    @Test
    void download() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        assertEquals(
                "sample",
                new String(
                        mock.client
                                .helmConversion()
                                .runs()
                                .download(
                                        java.util.UUID.fromString(
                                                "3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                        java.util.UUID.fromString(
                                                "3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                        java.util.UUID.fromString(
                                                "3fa85f64-5717-4562-b3fc-2c963f66afa6"))
                                .bytes(),
                        java.nio.charset.StandardCharsets.UTF_8));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/download"),
                mock.requests);
    }

    @Test
    void listFiles() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"content\":\"sample\",\"path\":\"sample\",\"sha256\":\"sample\"}]");
        mock.client
                .helmConversion()
                .runs()
                .listFiles(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/files"),
                mock.requests);
    }
}
