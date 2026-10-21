// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AlertRulesTest {

    @Test
    void listOrganizationAlertingAlertablePanels() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"panel_id\":\"sample\",\"resource_kind\":\"postgres\",\"title\":\"sample\",\"unit\":\"count\"}]");
        mock.client
                .alertRules()
                .listOrganizationAlertingAlertablePanels(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/alertable-panels"),
                mock.requests);
    }
}
