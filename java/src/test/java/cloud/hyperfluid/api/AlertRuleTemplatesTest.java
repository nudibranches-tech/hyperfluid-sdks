// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AlertRuleTemplatesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"templates\":[{\"comparator\":\"lt\",\"default_for_seconds\":2147483647,\"description\":\"sample\",\"id\":\"sample\",\"panel_id\":\"sample\",\"resource_kind\":\"github_runner_pool\",\"title\":\"sample\"}]}");
        mock.client
                .alertRuleTemplates()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alert-rule-templates"),
                mock.requests);
    }

    @Test
    void instantiate() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"channel_ids\":[\"00000000-0000-0000-0000-000000000000\"],\"comparator\":\"gt\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"for_seconds\":2147483647,\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"panel_id\":\"sample\",\"resource_kind\":\"hf_key_value_cache\",\"resource_name\":\"sample\",\"resource_ref\":\"sample\",\"state\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .alertRuleTemplates()
                .instantiate(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "template_id",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.InstantiateAlertRuleTemplateBody.class,
                                "{\"resource_ref\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alert-rule-templates/template_id/instantiate"),
                mock.requests);
    }
}
