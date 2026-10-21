// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AlertingSettingsBindingsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"channel_ids\":[\"00000000-0000-0000-0000-000000000000\"],\"signal\":\"sample\"}]");
        mock.client
                .alertingSettings()
                .bindings()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .alertingSettings()
                .bindings()
                .update(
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
}
