// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class LogInvestigationsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"waiting_for_session\",\"steps_total\":123456789,\"subject\":{\"id\":\"sample\",\"kind\":\"sample\",\"name\":\"sample\"}}]");
        mock.client
                .logInvestigations()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"elapsed_ms\":9007199254740993,\"events\":[{\"kind\":\"run_status\",\"elapsed_ms\":9007199254740993,\"status\":\"paused\",\"step\":-2147483648,\"steps_max\":-123456789,\"tokens_max\":9007199254740993,\"tokens_used\":9007199254740993,\"turn\":123456789}],\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"lines\":[{\"message\":\"sample\",\"ts\":\"2024-03-15T10:30:45.123+02:00\"}],\"masked\":{\"by_kind\":{\"alpha\":2147483647},\"total\":2147483647},\"model\":\"sample\",\"status\":\"finished\",\"step\":-123456789,\"steps_max\":-2147483648,\"subject\":{\"id\":\"sample\",\"kind\":\"sample\",\"name\":\"sample\"},\"tokens_max\":9007199254740993,\"tokens_used\":9007199254740993,\"turn\":123456789,\"view\":{\"end\":\"2023-12-31T23:59:59.999-05:30\",\"start\":\"2023-12-31T23:59:59.999-05:30\"}}");
        mock.client
                .logInvestigations()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateLogInvestigationRequest.class,
                                "{\"lines\":[{\"message\":\"sample\",\"ts\":\"2023-12-31T23:59:59.999-05:30\"}],\"subject\":{\"kind\":\"container_app\",\"id\":\"00000000-0000-0000-0000-000000000000\"},\"view\":{\"end\":\"2024-03-15T10:30:45.123+02:00\",\"start\":\"2023-12-31T23:59:59.999-05:30\"}}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations"),
                mock.requests);
    }

    @Test
    void deleteAll() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"deleted\":-9007199254740993}");
        mock.client
                .logInvestigations()
                .deleteAll(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"elapsed_ms\":9007199254740993,\"events\":[{\"kind\":\"run_status\",\"elapsed_ms\":9007199254740993,\"status\":\"paused\",\"step\":-2147483648,\"steps_max\":-123456789,\"tokens_max\":9007199254740993,\"tokens_used\":9007199254740993,\"turn\":123456789}],\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"lines\":[{\"message\":\"sample\",\"ts\":\"2024-03-15T10:30:45.123+02:00\"}],\"masked\":{\"by_kind\":{\"alpha\":2147483647},\"total\":2147483647},\"model\":\"sample\",\"status\":\"finished\",\"step\":-123456789,\"steps_max\":-2147483648,\"subject\":{\"id\":\"sample\",\"kind\":\"sample\",\"name\":\"sample\"},\"tokens_max\":9007199254740993,\"tokens_used\":9007199254740993,\"turn\":123456789,\"view\":{\"end\":\"2023-12-31T23:59:59.999-05:30\",\"start\":\"2023-12-31T23:59:59.999-05:30\"}}");
        mock.client
                .logInvestigations()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .logInvestigations()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void credential() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .logInvestigations()
                .credential(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/credential"),
                mock.requests);
    }

    @Test
    void listEvents() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "text/event-stream",
                        "data:"
                            + " {\"kind\":\"run_status\",\"elapsed_ms\":-9007199254740993,\"status\":\"finished\",\"step\":2147483647,\"steps_max\":-123456789,\"tokens_max\":9007199254740993,\"tokens_used\":-9007199254740993,\"turn\":2147483647}\n\n");
        try (var stream =
                mock.client
                        .logInvestigations()
                        .listEvents(
                                java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                java.util.UUID.fromString(
                                        "3fa85f64-5717-4562-b3fc-2c963f66afa6"))) {
            stream.forEach(event -> {});
        }
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/events"),
                mock.requests);
    }

    @Test
    void feedback() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .logInvestigations()
                .feedback(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.LogInvestigationFeedbackRequest.class,
                                "{\"useful\":false}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/feedback"),
                mock.requests);
    }

    @Test
    void createFollowUp() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .logInvestigations()
                .createFollowUp(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.FollowUpLogInvestigationRequest.class,
                                "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/follow-ups"),
                mock.requests);
    }

    @Test
    void steer() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .logInvestigations()
                .steer(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SteerLogInvestigationRequest.class,
                                "{\"message\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/steer"),
                mock.requests);
    }

    @Test
    void stop() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .logInvestigations()
                .stop(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/stop"),
                mock.requests);
    }
}
