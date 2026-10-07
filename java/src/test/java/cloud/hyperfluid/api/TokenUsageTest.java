// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class TokenUsageTest {

    @Test
    void listByModel() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"input_tokens\":-9007199254740993,\"model\":\"sample\",\"output_tokens\":-9007199254740993,\"request_count\":9007199254740993}]");
        mock.client
                .tokenUsage()
                .listByModel(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/by-model"),
                mock.requests);
    }

    @Test
    void listByPrincipal() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"input_tokens\":-9007199254740993,\"output_tokens\":9007199254740993,\"principal_id\":\"sample\",\"principal_type\":\"sample\",\"request_count\":-9007199254740993}]");
        mock.client
                .tokenUsage()
                .listByPrincipal(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/by-principal"),
                mock.requests);
    }

    @Test
    void retrieveReport() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        mock.client
                .tokenUsage()
                .retrieveReport(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/report.pdf"),
                mock.requests);
    }

    @Test
    void retrieveSummary() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"input_tokens\":-9007199254740993,\"output_tokens\":9007199254740993,\"request_count\":-9007199254740993,\"total_tokens\":9007199254740993}");
        mock.client
                .tokenUsage()
                .retrieveSummary(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/summary"),
                mock.requests);
    }

    @Test
    void listTimeseriesByModel() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"input_tokens\":-9007199254740993,\"model\":\"sample\",\"output_tokens\":-9007199254740993,\"ts\":9007199254740993}]");
        mock.client
                .tokenUsage()
                .listTimeseriesByModel(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/timeseries/by-model"),
                mock.requests);
    }

    @Test
    void listTimeseriesByPrincipal() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"input_tokens\":-9007199254740993,\"output_tokens\":9007199254740993,\"principal_id\":\"sample\",\"principal_type\":\"sample\",\"ts\":-9007199254740993}]");
        mock.client
                .tokenUsage()
                .listTimeseriesByPrincipal(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/token-usage/timeseries/by-principal"),
                mock.requests);
    }
}
