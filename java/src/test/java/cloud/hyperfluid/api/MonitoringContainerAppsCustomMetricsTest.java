// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class MonitoringContainerAppsCustomMetricsTest {

    @Test
    void listNames() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"names\":[\"sample\"],\"range\":\"sample\",\"resource_id\":\"sample\"}");
        mock.client
                .monitoring()
                .containerApps()
                .customMetrics()
                .listNames(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/custom-metrics/names"),
                mock.requests);
    }

    @Test
    void query() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"end\":-9007199254740993,\"range\":\"sample\",\"resource_id\":\"sample\",\"series\":[{\"label\":\"sample\",\"labels\":{\"alpha\":\"sample\"},\"points\":[{\"ts\":9007199254740993}]}],\"start\":-9007199254740993,\"step_seconds\":9007199254740993,\"truncated\":false}");
        mock.client
                .monitoring()
                .containerApps()
                .customMetrics()
                .query(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CustomMetricsQueryRequest.class,
                                "{\"query\":\"sample\",\"range\":\"6h\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/custom-metrics/query"),
                mock.requests);
    }
}
