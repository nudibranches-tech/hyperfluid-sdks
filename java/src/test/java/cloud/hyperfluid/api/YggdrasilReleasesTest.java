// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilReleasesTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"changes\":[{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"describe\",\"number\":123456789,\"title\":\"sample\"}],\"check_plans\":[{\"example\":\"sample\",\"state\":\"unwritten\",\"steps\":[{\"expect_status\":-2147483648,\"method\":\"sample\",\"path\":\"sample\"}]}],\"checks\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"contributors\":[\"00000000-0000-0000-0000-000000000000\"],\"digests\":{\"alpha\":\"sample\"},\"examples\":[\"sample\"],\"next\":{\"step\":\"write_needs\",\"who\":[{\"kind\":\"user\"}]},\"pins\":[{\"action\":\"return\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"environment\":\"staging\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"release_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}],\"release\":{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"patch\":-123456789,\"spec_version\":123456789,\"stage\":\"signed_off\",\"status\":\"running\"},\"unreviewed_commits\":[{\"from\":\"sample\",\"to\":\"sample\"}]}");
        mock.client
                .yggdrasil()
                .releases()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void approve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"can_approve\":[\"00000000-0000-0000-0000-000000000000\"],\"facts\":{\"models\":[{\"external\":true,\"resource\":\"sample\"}],\"monthly_credits\":-9007199254740993,\"resources\":[{\"id\":\"sample\",\"kind\":\"model\"}]},\"needed\":[{\"approver\":{\"type\":\"group\",\"group_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789}],\"partial\":true,\"rules\":[{\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":-123456789}],\"subject_hash\":\"sample\",\"unmet\":[{\"approver\":{\"type\":\"group\",\"group_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789}]}");
        mock.client
                .yggdrasil()
                .releases()
                .approve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ApproveChangeRequest.class,
                                "{\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":123456789,\"subject_hash\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6/approvals"),
                mock.requests);
    }

    @Test
    void listRules() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"can_approve\":[\"00000000-0000-0000-0000-000000000000\"],\"facts\":{\"models\":[{\"external\":true,\"resource\":\"sample\"}],\"monthly_credits\":-9007199254740993,\"resources\":[{\"id\":\"sample\",\"kind\":\"model\"}]},\"needed\":[{\"approver\":{\"type\":\"group\",\"group_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789}],\"partial\":true,\"rules\":[{\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":-123456789}],\"subject_hash\":\"sample\",\"unmet\":[{\"approver\":{\"type\":\"group\",\"group_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789}]}");
        mock.client
                .yggdrasil()
                .releases()
                .listRules(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6/rules"),
                mock.requests);
    }

    @Test
    void signOff() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"changes\":[{\"author_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"describe\",\"number\":123456789,\"title\":\"sample\"}],\"check_plans\":[{\"example\":\"sample\",\"state\":\"unwritten\",\"steps\":[{\"expect_status\":-2147483648,\"method\":\"sample\",\"path\":\"sample\"}]}],\"checks\":[{\"content\":\"sample\",\"path\":\"sample\"}],\"contributors\":[\"00000000-0000-0000-0000-000000000000\"],\"digests\":{\"alpha\":\"sample\"},\"examples\":[\"sample\"],\"next\":{\"step\":\"write_needs\",\"who\":[{\"kind\":\"user\"}]},\"pins\":[{\"action\":\"return\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"environment\":\"staging\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"release_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}],\"release\":{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"patch\":-123456789,\"spec_version\":123456789,\"stage\":\"signed_off\",\"status\":\"running\"},\"unreviewed_commits\":[{\"from\":\"sample\",\"to\":\"sample\"}]}");
        mock.client
                .yggdrasil()
                .releases()
                .signOff(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(cloud.hyperfluid.models.SignOffRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6/sign-off"),
                mock.requests);
    }
}
