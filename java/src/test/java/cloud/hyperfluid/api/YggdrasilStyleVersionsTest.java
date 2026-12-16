// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilStyleVersionsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"published_at\":\"2024-03-15T10:30:45.123+02:00\",\"published_by\":\"00000000-0000-0000-0000-000000000000\",\"published_by_name\":\"sample\",\"theme_sha256\":\"sample\",\"version\":2147483647}]");
        mock.client
                .yggdrasil()
                .style()
                .versions()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/versions"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"published_at\":\"2023-12-31T23:59:59.999-05:30\",\"published_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"published_by_name\":\"sample\",\"theme_sha256\":\"sample\",\"version\":123456789,\"contrast\":{\"pairs\":[{\"bg\":\"accent-strong\",\"fg\":\"success-surface\",\"min\":-0.000123456789,\"pass\":false,\"ratio\":0.1}],\"pass\":false},\"ui_version\":\"sample\",\"values\":{}}");
        mock.client
                .yggdrasil()
                .style()
                .versions()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        1);
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/versions/1"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .yggdrasil()
                .style()
                .versions()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        1);
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/versions/1"),
                mock.requests);
    }
}
