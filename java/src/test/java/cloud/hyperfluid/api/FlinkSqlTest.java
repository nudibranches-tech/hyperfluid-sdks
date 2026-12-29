// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class FlinkSqlTest {

    @Test
    void listFlinkDeploymentSqlCatalogs() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"catalogs\":[\"sample\"]}");
        mock.client
                .flinkSql()
                .listFlinkDeploymentSqlCatalogs(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/catalogs"),
                mock.requests);
    }

    @Test
    void sqlDeployFlinkDeployment() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"mode\":\"application\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"phase\":\"sample\",\"ram_mib\":-9007199254740993,\"spec\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"vcpu_millis\":-9007199254740993}");
        mock.client
                .flinkSql()
                .sqlDeployFlinkDeployment(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.DeployFlinkSqlJobRequest.class,
                                "{\"name\":\"sample\",\"parallelism\":123456789,\"statement\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/deploy"),
                mock.requests);
    }
}
