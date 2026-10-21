// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AlertingSettingsTest {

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
}
