// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilTest {

    @Test
    void wakeApp() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"awake\":false}");
        mock.client
                .yggdrasil()
                .wakeApp(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/wake"),
                mock.requests);
    }

    @Test
    void retrieveHome() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"can_change_settings\":false,\"can_create_team\":true,\"nodes\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"part\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\",\"spec_version\":-2147483648,\"steward_required\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"products\":[{\"coverage\":{\"access_not_enforced\":-123456789,\"examples\":-123456789,\"failing\":123456789,\"not_tested\":-2147483648,\"passing\":-2147483648,\"rules_not_covered\":-2147483648},\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"needs_owner\":true,\"open_work\":-123456789,\"slug\":\"sample\"}],\"settings\":{\"preset\":\"organisation\"},\"suggest_solo\":true,\"teams\":[{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\"}]}");
        mock.client
                .yggdrasil()
                .retrieveHome(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/home"),
                mock.requests);
    }

    @Test
    void retrieveInbox() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"kind\":\"sign_off\",\"mine\":true,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"product_name\":\"sample\",\"step\":\"stage\",\"who\":[{\"kind\":\"group\"}]}],\"next\":[{\"kind\":\"failing\",\"mine\":true,\"product_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"product_name\":\"sample\",\"step\":\"update_plan\",\"who\":[{\"kind\":\"ai\"}]}],\"unread\":[{\"product_id\":\"00000000-0000-0000-0000-000000000000\",\"product_name\":\"sample\"}]}");
        mock.client
                .yggdrasil()
                .retrieveInbox(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/inbox"),
                mock.requests);
    }

    @Test
    void updatePlanTask() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"doc\":{\"change_slug\":\"sample\",\"data\":[{\"entity\":\"sample\",\"node\":\"sample\",\"op\":\"retype_field\"}],\"edges\":[{\"from\":\"sample\",\"op\":\"add\",\"to\":\"sample\",\"type\":\"stores_in\"}],\"tasks\":[{\"key\":\"sample\",\"kind\":\"migrate\",\"node\":\"sample\",\"title\":\"sample\"}],\"touched\":[{\"items\":[{\"key\":\"sample\",\"op\":\"add\"}],\"layers\":[\"code\"],\"node\":\"sample\"}],\"v\":-2147483648},\"hash\":\"sample\",\"invariants\":[{\"findings\":[{\"message\":\"sample\",\"node\":\"sample\",\"refs\":[\"sample\"]}],\"id\":\"I2\",\"status\":\"pass\"}],\"notes\":[{\"about\":[\"sample\"],\"id\":\"sample\",\"source\":\"ai\",\"text\":\"sample\"}],\"plan_id\":\"00000000-0000-0000-0000-000000000000\",\"revision\":123456789,\"scope\":\"cross_boundary\",\"source\":\"ai\",\"stale\":false,\"tasks\":[{\"executor\":{\"kind\":\"human\"},\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key\":\"sample\",\"status\":\"cancelled\"}]}");
        mock.client
                .yggdrasil()
                .updatePlanTask(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(cloud.hyperfluid.models.UpdateTaskRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/plan-tasks/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void retrievePortfolio() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"apps\":[{\"changing\":false,\"health\":{\"state\":\"down\"},\"model_purposes\":[\"sample\"],\"name\":\"sample\",\"product_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"unread\":false,\"uses\":[\"model\"]}],\"counts\":{\"changing\":-123456789,\"in_use\":-123456789,\"waiting_approval\":-123456789}}");
        mock.client
                .yggdrasil()
                .retrievePortfolio(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/portfolio"),
                mock.requests);
    }

    @Test
    void retrieveProductDraft() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{}");
        mock.client
                .yggdrasil()
                .retrieveProductDraft(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft"),
                mock.requests);
    }

    @Test
    void updateProductDraft() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"form\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"saved_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .yggdrasil()
                .updateProductDraft(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SaveProductDraftRequest.class,
                                "{\"form\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft"),
                mock.requests);
    }

    @Test
    void deleteProductDraft() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .yggdrasil()
                .deleteProductDraft(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/product-draft"),
                mock.requests);
    }

    @Test
    void retrieveReadiness() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"blocking\":false,\"can_fix\":false,\"code\":\"sample\",\"text\":\"sample\"}],\"ready\":false}");
        mock.client
                .yggdrasil()
                .retrieveReadiness(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/readiness"),
                mock.requests);
    }

    @Test
    void listTemplates() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"id\":\"sample\",\"name\":\"sample\",\"parts\":[{\"health\":\"sample\",\"kind\":\"job\",\"name\":\"sample\",\"port\":-2147483648,\"runtime\":\"sample\"}],\"sign_in\":false}]");
        mock.client
                .yggdrasil()
                .listTemplates(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/templates"),
                mock.requests);
    }
}
