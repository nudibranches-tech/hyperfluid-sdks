// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class FlinkSqlSessionsTest {

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"session_id\":\"00000000-0000-0000-0000-000000000000\"}");
        mock.client
                .flinkSql()
                .sessions()
                .create(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions"),
                mock.requests);
    }

    @Test
    void close() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .flinkSql()
                .sessions()
                .close(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listOperationResults() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"columns\":[{\"data_type\":\"sample\",\"name\":\"sample\"}],\"end_of_stream\":true,\"rows\":[[{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}]],\"truncated\":false}");
        mock.client
                .flinkSql()
                .sessions()
                .listOperationResults(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/operations/3fa85f64-5717-4562-b3fc-2c963f66afa6/results"),
                mock.requests);
    }

    @Test
    void createStatement() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"operation_id\":\"00000000-0000-0000-0000-000000000000\"}");
        mock.client
                .flinkSql()
                .sessions()
                .createStatement(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ExecuteFlinkSqlStatementRequest.class,
                                "{\"statement\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/statements"),
                mock.requests);
    }
}
