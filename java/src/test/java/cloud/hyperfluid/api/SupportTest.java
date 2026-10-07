// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SupportTest {

    @Test
    void listTickets() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"category\":\"billing\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by_display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_activity_at\":\"2024-03-15T10:30:45.123+02:00\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"priority\":\"high\",\"reference\":\"sample\",\"status\":\"pending_support\",\"subject\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]");
        mock.client
                .support()
                .listTickets(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets"),
                mock.requests);
    }

    @Test
    void createTicket() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"category\":\"billing\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by_display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_activity_at\":\"2024-03-15T10:30:45.123+02:00\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"priority\":\"high\",\"reference\":\"sample\",\"status\":\"pending_support\",\"subject\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .support()
                .createTicket(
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
    void retrieveTicket() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"category\":\"billing\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by_display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_activity_at\":\"2024-03-15T10:30:45.123+02:00\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"priority\":\"high\",\"reference\":\"sample\",\"status\":\"pending_support\",\"subject\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .support()
                .retrieveTicket(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listTicketEvents() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"actor_display\":\"sample\",\"actor_kind\":\"org_user\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"sample\"}]");
        mock.client
                .support()
                .listTicketEvents(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/events"),
                mock.requests);
    }

    @Test
    void listTicketMessages() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"author_display\":\"sample\",\"author_kind\":\"org_user\",\"body_markdown\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"ticket_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}]");
        mock.client
                .support()
                .listTicketMessages(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/messages"),
                mock.requests);
    }

    @Test
    void createTicketMessage() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"author_display\":\"sample\",\"author_kind\":\"org_user\",\"body_markdown\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"ticket_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}");
        mock.client
                .support()
                .createTicketMessage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateSupportMessageRequest.class,
                                "{\"body_markdown\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/support/tickets/3fa85f64-5717-4562-b3fc-2c963f66afa6/messages"),
                mock.requests);
    }

    @Test
    void statusTicket() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"category\":\"billing\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by_display\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_activity_at\":\"2024-03-15T10:30:45.123+02:00\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"priority\":\"high\",\"reference\":\"sample\",\"status\":\"pending_support\",\"subject\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .support()
                .statusTicket(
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
