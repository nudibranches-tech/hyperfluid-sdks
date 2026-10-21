// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class IcebergHealthScanApiTest {

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"scan\":{\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"tables_failed\":2147483647,\"tables_scanned\":-123456789}}");
        mock.client
                .icebergHealth()
                .scan()
                .create(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan"),
                mock.requests);
    }

    @Test
    void retrieveLatest() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data_container_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"tables_failed\":-123456789,\"tables_scanned\":123456789}");
        mock.client
                .icebergHealth()
                .scan()
                .retrieveLatest(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan/latest"),
                mock.requests);
    }
}
