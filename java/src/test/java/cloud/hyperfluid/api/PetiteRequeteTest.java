// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class PetiteRequeteTest {

    @Test
    void listHarborTinyQueryAnalyticsSlowQueries() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sql_text\":\"sample\",\"status\":\"sample\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"}]");
        mock.client
                .petiteRequete()
                .listHarborTinyQueryAnalyticsSlowQueries(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/slow-queries"),
                mock.requests);
    }

    @Test
    void retrieveHarborTinyQueryAnalyticsSummary() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"failed_queries\":-9007199254740993,\"success_rate\":-0.000123456789,\"successful_queries\":9007199254740993,\"total_queries\":9007199254740993}");
        mock.client
                .petiteRequete()
                .retrieveHarborTinyQueryAnalyticsSummary(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/summary"),
                mock.requests);
    }

    @Test
    void listHarborTinyQueryAnalyticsTrends() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"granularity\":\"sample\",\"points\":[{\"bucket\":\"2023-12-31T23:59:59.999-05:30\",\"failed_count\":-9007199254740993,\"query_count\":9007199254740993}]}");
        mock.client
                .petiteRequete()
                .listHarborTinyQueryAnalyticsTrends(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/trends"),
                mock.requests);
    }

    @Test
    void listHarborTinyQueryHistory() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"sql_text\":\"sample\",\"status\":\"sample\",\"user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}");
        mock.client
                .petiteRequete()
                .listHarborTinyQueryHistory(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/history"),
                mock.requests);
    }

    @Test
    void listHarborTinyQueryLimits() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"default_timeout_seconds\":-9007199254740993,\"max_timeout_seconds\":9007199254740993,\"min_timeout_seconds\":-9007199254740993}");
        mock.client
                .petiteRequete()
                .listHarborTinyQueryLimits(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/limits"),
                mock.requests);
    }

    @Test
    void listHarborTinyQueryQueries() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sql_text\":\"sample\",\"tags\":[\"sample\"],\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"visibility\":\"sample\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}");
        mock.client
                .petiteRequete()
                .listHarborTinyQueryQueries(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/queries"),
                mock.requests);
    }

    @Test
    void listHarborTinyQueryQueriesTags() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"tags\":[\"sample\"]}");
        mock.client
                .petiteRequete()
                .listHarborTinyQueryQueriesTags(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/queries/tags"),
                mock.requests);
    }

    @Test
    void tinyQueryCopilotGenerate() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"model\":\"sample\",\"sql\":\"sample\",\"statement_type\":\"sample\"}");
        mock.client
                .petiteRequete()
                .tinyQueryCopilotGenerate(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SqlCopilotRequest.class,
                                "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\"}"));
        assertEquals(List.of("POST /api/v1/tiny-query/copilot/generate"), mock.requests);
    }

    @Test
    void tinyQueryExecute() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"columns\":[{\"data_type\":\"sample\",\"name\":\"sample\"}],\"execution_time_ms\":9007199254740993,\"has_more\":false,\"query_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rows\":[[{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}]],\"total_rows\":9007199254740993}");
        mock.client
                .petiteRequete()
                .tinyQueryExecute(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ExecuteRequest.class,
                                "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"sql\":\"sample\"}"));
        assertEquals(List.of("POST /api/v1/tiny-query/execute"), mock.requests);
    }

    @Test
    void retrieveTinyQueryHistory() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sql_text\":\"sample\",\"status\":\"sample\",\"user_id\":\"00000000-0000-0000-0000-000000000000\"}");
        mock.client
                .petiteRequete()
                .retrieveTinyQueryHistory(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/tiny-query/history/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void cancelTinyQueryHistory() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .petiteRequete()
                .cancelTinyQueryHistory(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/tiny-query/history/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel"),
                mock.requests);
    }

    @Test
    void createTinyQueryQuery() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sql_text\":\"sample\",\"tags\":[\"sample\"],\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"visibility\":\"sample\"}");
        mock.client
                .petiteRequete()
                .createTinyQueryQuery(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateSavedQueryRequest.class,
                                "{\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sql_text\":\"sample\",\"title\":\"sample\"}"));
        assertEquals(List.of("POST /api/v1/tiny-query/queries"), mock.requests);
    }

    @Test
    void retrieveTinyQueryQuery() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sql_text\":\"sample\",\"tags\":[\"sample\"],\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"visibility\":\"sample\"}");
        mock.client
                .petiteRequete()
                .retrieveTinyQueryQuery(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateTinyQueryQuery() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sql_text\":\"sample\",\"tags\":[\"sample\"],\"title\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"visibility\":\"sample\"}");
        mock.client
                .petiteRequete()
                .updateTinyQueryQuery(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateSavedQueryRequest.class, "{}"));
        assertEquals(
                List.of("PUT /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteTinyQueryQuery() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .petiteRequete()
                .deleteTinyQueryQuery(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("DELETE /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void runTinyQueryQuery() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"columns\":[{\"data_type\":\"sample\",\"name\":\"sample\"}],\"execution_time_ms\":9007199254740993,\"has_more\":false,\"query_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rows\":[[{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}]],\"total_rows\":9007199254740993}");
        mock.client
                .petiteRequete()
                .runTinyQueryQuery(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("POST /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6/run"),
                mock.requests);
    }

    @Test
    void retrieveTinyQueryResult() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"has_more\":false,\"rows\":[[{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}]],\"total_rows\":-9007199254740993}");
        mock.client
                .petiteRequete()
                .retrieveTinyQueryResult(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/tiny-query/results/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void createTinyQueryRun() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"query_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"completed\"}");
        mock.client
                .petiteRequete()
                .createTinyQueryRun(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ExecuteRequest.class,
                                "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"sql\":\"sample\"}"));
        assertEquals(List.of("POST /api/v1/tiny-query/runs"), mock.requests);
    }

    @Test
    void retrieveTinyQueryRun() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"query_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"completed\"}");
        mock.client
                .petiteRequete()
                .retrieveTinyQueryRun(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/tiny-query/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void retrieveTinyQuerySchema() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"catalogs\":[{\"catalog_name\":\"sample\",\"schemas\":[{\"schema_name\":\"sample\",\"tables\":[{\"catalog_name\":\"sample\",\"columns\":[{\"data_type\":\"Timestamp\",\"name\":\"sample\"}],\"schema_name\":\"sample\",\"table_name\":\"sample\"}]}]}]}");
        mock.client
                .petiteRequete()
                .retrieveTinyQuerySchema(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/tiny-query/schema/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
