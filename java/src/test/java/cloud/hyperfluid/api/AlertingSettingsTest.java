// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AlertingSettingsTest {

    @Test
    void listOrganizationAlertingBindings() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"channel_ids\":[\"00000000-0000-0000-0000-000000000000\"],\"signal\":\"sample\"}]");
        mock.client
                .alertingSettings()
                .listOrganizationAlertingBindings(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings"),
                mock.requests);
    }

    @Test
    void updateOrganizationAlertingBinding() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .alertingSettings()
                .updateOrganizationAlertingBinding(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "signal",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetBindingsBody.class,
                                "{\"channel_ids\":[\"00000000-0000-0000-0000-000000000000\"]}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings/signal"),
                mock.requests);
    }

    @Test
    void listOrganizationAlertingChannels() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"slack_webhook\",\"name\":\"sample\",\"recipients\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]");
        mock.client
                .alertingSettings()
                .listOrganizationAlertingChannels(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels"),
                mock.requests);
    }

    @Test
    void createOrganizationAlertingChannel() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"slack_webhook\",\"name\":\"sample\",\"recipients\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .alertingSettings()
                .createOrganizationAlertingChannel(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ChannelBody.class,
                                "{\"kind\":\"email\",\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels"),
                mock.requests);
    }

    @Test
    void updateOrganizationAlertingChannel() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"slack_webhook\",\"name\":\"sample\",\"recipients\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .alertingSettings()
                .updateOrganizationAlertingChannel(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ChannelBody.class,
                                "{\"kind\":\"email\",\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteOrganizationAlertingChannel() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .alertingSettings()
                .deleteOrganizationAlertingChannel(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void testOrganizationAlertingChannel() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .alertingSettings()
                .testOrganizationAlertingChannel(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6/test"),
                mock.requests);
    }

    @Test
    void listOrganizationAlertingEvents() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"fired_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"resource_id\":\"sample\",\"resource_name\":\"sample\",\"severity\":\"sample\",\"signal\":\"sample\",\"status\":\"sample\",\"value_pct\":0.1}]");
        mock.client
                .alertingSettings()
                .listOrganizationAlertingEvents(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/events"),
                mock.requests);
    }

    @Test
    void listOrganizationAlertingThresholds() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"critical_is_override\":false,\"critical_pct\":123456789,\"signal\":\"sample\",\"warning_is_override\":true,\"warning_pct\":-2147483648}]");
        mock.client
                .alertingSettings()
                .listOrganizationAlertingThresholds(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds"),
                mock.requests);
    }

    @Test
    void updateOrganizationAlertingThreshold() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"critical_is_override\":false,\"critical_pct\":123456789,\"signal\":\"sample\",\"warning_is_override\":true,\"warning_pct\":-2147483648}");
        mock.client
                .alertingSettings()
                .updateOrganizationAlertingThreshold(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "signal",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetThresholdsBody.class,
                                "{\"critical_pct\":-2147483648,\"warning_pct\":123456789}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal"),
                mock.requests);
    }

    @Test
    void deleteOrganizationAlertingThreshold() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"critical_is_override\":false,\"critical_pct\":123456789,\"signal\":\"sample\",\"warning_is_override\":true,\"warning_pct\":-2147483648}");
        mock.client
                .alertingSettings()
                .deleteOrganizationAlertingThreshold(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "signal");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal"),
                mock.requests);
    }
}
