// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SupportTicketsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"category\":\"billing\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by_display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_activity_at\":\"2024-03-15T10:30:45.123+02:00\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"priority\":\"normal\",\"reference\":\"sample\",\"status\":\"pending_customer\",\"subject\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]");
        mock.client
                .support()
                .tickets()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"category\":\"billing\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by_display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_activity_at\":\"2024-03-15T10:30:45.123+02:00\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"priority\":\"normal\",\"reference\":\"sample\",\"status\":\"pending_customer\",\"subject\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .support()
                .tickets()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateSupportTicketRequest.class,
                                "{\"body_markdown\":\"sample\",\"subject\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"category\":\"billing\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by_display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_activity_at\":\"2024-03-15T10:30:45.123+02:00\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"priority\":\"normal\",\"reference\":\"sample\",\"status\":\"pending_customer\",\"subject\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .support()
                .tickets()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listEvents() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"actor_display\":\"sample\",\"actor_kind\":\"org_user\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"sample\"}]");
        mock.client
                .support()
                .tickets()
                .listEvents(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/events"),
                mock.requests);
    }

    @Test
    void status() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"category\":\"billing\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by_display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_activity_at\":\"2024-03-15T10:30:45.123+02:00\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"priority\":\"normal\",\"reference\":\"sample\",\"status\":\"pending_customer\",\"subject\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .support()
                .tickets()
                .status(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateTicketStatusRequest.class,
                                "{\"status\":\"open\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/status"),
                mock.requests);
    }
}
