// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AlertRulesRulesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"channel_ids\":[\"00000000-0000-0000-0000-000000000000\"],\"comparator\":\"gt\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"for_seconds\":2147483647,\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"panel_id\":\"sample\",\"resource_kind\":\"hf_key_value_cache\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\",\"state\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]");
        mock.client
                .alertRules()
                .rules()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"channel_ids\":[\"00000000-0000-0000-0000-000000000000\"],\"comparator\":\"gt\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"for_seconds\":2147483647,\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"panel_id\":\"sample\",\"resource_kind\":\"hf_key_value_cache\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\",\"state\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .alertRules()
                .rules()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AlertRuleBody.class,
                                "{\"comparator\":\"gt\",\"panel_id\":\"sample\",\"resource_kind\":\"stream_connector\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"channel_ids\":[\"00000000-0000-0000-0000-000000000000\"],\"comparator\":\"gt\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"for_seconds\":2147483647,\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"panel_id\":\"sample\",\"resource_kind\":\"hf_key_value_cache\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\",\"state\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .alertRules()
                .rules()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AlertRuleBody.class,
                                "{\"comparator\":\"gt\",\"panel_id\":\"sample\",\"resource_kind\":\"stream_connector\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .alertRules()
                .rules()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
