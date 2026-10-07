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
                        "[{\"panel_id\":\"sample\",\"resource_kind\":\"kafka\",\"title\":\"sample\",\"unit\":\"count\"}]");
        mock.client
                .alertRules()
                .listOrganizationAlertingAlertablePanels(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/alertable-panels"),
                mock.requests);
    }

    @Test
    void listOrganizationAlertingRules() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"comparator\":\"lt\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"enabled\":true,\"for_seconds\":-2147483648,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"panel_id\":\"sample\",\"resource_kind\":\"model\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\",\"state\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]");
        mock.client
                .alertRules()
                .listOrganizationAlertingRules(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules"),
                mock.requests);
    }

    @Test
    void createOrganizationAlertingRule() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"comparator\":\"lt\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"enabled\":true,\"for_seconds\":-2147483648,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"panel_id\":\"sample\",\"resource_kind\":\"model\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\",\"state\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .alertRules()
                .createOrganizationAlertingRule(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AlertRuleBody.class,
                                "{\"comparator\":\"lt\",\"panel_id\":\"sample\",\"resource_kind\":\"container_app\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules"),
                mock.requests);
    }

    @Test
    void updateOrganizationAlertingRule() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"comparator\":\"lt\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"enabled\":true,\"for_seconds\":-2147483648,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"panel_id\":\"sample\",\"resource_kind\":\"model\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\",\"state\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .alertRules()
                .updateOrganizationAlertingRule(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AlertRuleBody.class,
                                "{\"comparator\":\"lt\",\"panel_id\":\"sample\",\"resource_kind\":\"container_app\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteOrganizationAlertingRule() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .alertRules()
                .deleteOrganizationAlertingRule(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
