// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AlertingMatrixBotsTest {

    @Test
    void listOrganizationAlertingMatrixBots() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"allow_unencrypted_rooms\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"password_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"preset\":\"generic\",\"recovery_key_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":{\"phase\":\"unknown\",\"relogin_pending\":false,\"relogin_required\":true,\"rooms\":[{\"room_id\":\"sample\",\"state\":\"joined\"}]},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_id\":\"sample\"}]");
        mock.client
                .alertingMatrixBots()
                .listOrganizationAlertingMatrixBots(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots"),
                mock.requests);
    }

    @Test
    void createOrganizationAlertingMatrixBot() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allow_unencrypted_rooms\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"password_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"preset\":\"generic\",\"recovery_key_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":{\"phase\":\"unknown\",\"relogin_pending\":false,\"relogin_required\":true,\"rooms\":[{\"room_id\":\"sample\",\"state\":\"joined\"}]},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_id\":\"sample\"}");
        mock.client
                .alertingMatrixBots()
                .createOrganizationAlertingMatrixBot(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.MatrixBotBody.class,
                                "{\"name\":\"sample\",\"password_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"preset\":\"generic\",\"recovery_key_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"user_id\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationAlertingMatrixBot() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allow_unencrypted_rooms\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"password_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"preset\":\"generic\",\"recovery_key_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":{\"phase\":\"unknown\",\"relogin_pending\":false,\"relogin_required\":true,\"rooms\":[{\"room_id\":\"sample\",\"state\":\"joined\"}]},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_id\":\"sample\"}");
        mock.client
                .alertingMatrixBots()
                .retrieveOrganizationAlertingMatrixBot(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateOrganizationAlertingMatrixBot() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allow_unencrypted_rooms\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"password_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"preset\":\"generic\",\"recovery_key_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":{\"phase\":\"unknown\",\"relogin_pending\":false,\"relogin_required\":true,\"rooms\":[{\"room_id\":\"sample\",\"state\":\"joined\"}]},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_id\":\"sample\"}");
        mock.client
                .alertingMatrixBots()
                .updateOrganizationAlertingMatrixBot(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.MatrixBotBody.class,
                                "{\"name\":\"sample\",\"password_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"preset\":\"generic\",\"recovery_key_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"user_id\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteOrganizationAlertingMatrixBot() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .alertingMatrixBots()
                .deleteOrganizationAlertingMatrixBot(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void reloginOrganizationAlertingMatrixBot() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allow_unencrypted_rooms\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"password_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"preset\":\"generic\",\"recovery_key_secret_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":{\"phase\":\"unknown\",\"relogin_pending\":false,\"relogin_required\":true,\"rooms\":[{\"room_id\":\"sample\",\"state\":\"joined\"}]},\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_id\":\"sample\"}");
        mock.client
                .alertingMatrixBots()
                .reloginOrganizationAlertingMatrixBot(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6/relogin"),
                mock.requests);
    }
}
