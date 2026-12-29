// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class FlinkSavepointsTest {

    @Test
    void restoreFlinkDeployment() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"mode\":\"application\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"phase\":\"sample\",\"ram_mib\":-9007199254740993,\"spec\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"vcpu_millis\":-9007199254740993}");
        mock.client
                .flinkSavepoints()
                .restoreFlinkDeployment(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.RestoreFlinkHfDeploymentRequest.class,
                                "{\"savepoint_id\":\"00000000-0000-0000-0000-000000000000\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/restore"),
                mock.requests);
    }

    @Test
    void listFlinkDeploymentSavepoints() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deployment_name\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"sample\",\"trigger\":\"upgrade\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}");
        mock.client
                .flinkSavepoints()
                .listFlinkDeploymentSavepoints(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/savepoints"),
                mock.requests);
    }

    @Test
    void createFlinkDeploymentSavepoint() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"deployment_name\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"phase\":\"sample\",\"trigger\":\"manual\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .flinkSavepoints()
                .createFlinkDeploymentSavepoint(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.TriggerFlinkHfSavepointRequest.class,
                                "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/savepoints"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .flinkSavepoints()
                .delete(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("DELETE /api/v1/flink-savepoints/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
