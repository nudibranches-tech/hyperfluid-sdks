// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AuditLogsTest {

    @Test
    void getAuditLogHandler() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"actor_kind\":\"unknown\",\"columns_accessed\":[\"sample\"],\"event_type\":\"sample\",\"id\":\"sample\",\"kind\":\"event\",\"oauth_id\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"resources\":[\"sample\"],\"timestamp\":\"2024-03-15T10:30:45.123+02:00\"}],\"has_more\":true,\"window_start\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .auditLogs()
                .getAuditLogHandler(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log"),
                mock.requests);
    }

    @Test
    void retrieveFreshness() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"collection_enabled\":false}");
        mock.client
                .auditLogs()
                .retrieveFreshness(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log/freshness"),
                mock.requests);
    }

    @Test
    void retrieveLive() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"actor_kind\":\"service_account\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"event\":{\"type\":\"data_dock_opa_evaluation\",\"data\":{\"decision_id\":\"sample\",\"labels\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"path\":\"sample\",\"requested_by\":\"sample\",\"timestamp\":\"sample\"}},\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"oauth_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"original_timestamp\":\"2024-03-15T10:30:45.123+02:00\"}]}");
        mock.client
                .auditLogs()
                .retrieveLive(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log/live"),
                mock.requests);
    }
}
