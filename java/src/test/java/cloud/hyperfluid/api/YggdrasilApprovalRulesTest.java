// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilApprovalRulesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"approver\":{\"type\":\"group\",\"group_id\":\"00000000-0000-0000-0000-000000000000\"},\"basis_version\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"reason\":\"sample\",\"seeded\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":-123456789,\"when\":{\"type\":\"external\"}}]");
        mock.client
                .yggdrasil()
                .approvalRules()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approver\":{\"type\":\"group\",\"group_id\":\"00000000-0000-0000-0000-000000000000\"},\"basis_version\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"reason\":\"sample\",\"seeded\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":-123456789,\"when\":{\"type\":\"external\"}}");
        mock.client
                .yggdrasil()
                .approvalRules()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.RuleDraft.class,
                                "{\"approver\":{\"type\":\"group\",\"group_id\":\"00000000-0000-0000-0000-000000000000\"},\"reason\":\"sample\",\"when\":{\"type\":\"external\"}}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules"),
                mock.requests);
    }

    @Test
    void evaluate() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"facts\":{\"models\":[{\"external\":true,\"resource\":\"sample\"}],\"monthly_credits\":9007199254740993,\"resources\":[{\"id\":\"sample\",\"kind\":\"bucket\"}]},\"needed\":[{\"approver\":{\"type\":\"group\",\"group_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789}],\"partial\":true,\"rules\":[{\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":-123456789}]}");
        mock.client
                .yggdrasil()
                .approvalRules()
                .evaluate(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.EvaluateRulesRequest.class,
                                "{\"from\":\"draft\",\"spec\":{\"capabilities\":[{\"slug\":\"sample\",\"title\":\"sample\"}]}}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/evaluate"),
                mock.requests);
    }

    @Test
    void listHistory() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"action\":\"deleted\",\"at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"version\":123456789}]");
        mock.client
                .yggdrasil()
                .approvalRules()
                .listHistory(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/history"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"approver\":{\"type\":\"group\",\"group_id\":\"00000000-0000-0000-0000-000000000000\"},\"basis_version\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"reason\":\"sample\",\"seeded\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":-123456789,\"when\":{\"type\":\"external\"}}");
        mock.client
                .yggdrasil()
                .approvalRules()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateRuleRequest.class,
                                "{\"approver\":{\"type\":\"group\",\"group_id\":\"00000000-0000-0000-0000-000000000000\"},\"reason\":\"sample\",\"when\":{\"type\":\"external\"},\"version\":123456789}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .yggdrasil()
                .approvalRules()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
