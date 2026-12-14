// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilChangesInstructionsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"at\":\"2024-03-15T10:30:45.123+02:00\",\"choices\":[{\"approvals\":[{\"approver\":{\"type\":\"group\",\"group_id\":\"00000000-0000-0000-0000-000000000000\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"00000000-0000-0000-0000-000000000000\",\"rule_version\":-123456789}],\"label\":\"sample\",\"later\":true,\"needs\":[{\"kind\":\"secret\"}],\"verdict\":[\"sample\"]}],\"dropped\":2147483647,\"kept\":[\"sample\"],\"pending\":true,\"proposed\":[{\"capability\":\"sample\",\"kind\":\"sample\",\"op\":\"sample\"}],\"state\":\"failed\"}]");
        mock.client
                .yggdrasil()
                .changes()
                .instructions()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"at\":\"2024-03-15T10:30:45.123+02:00\",\"by\":\"00000000-0000-0000-0000-000000000000\",\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"choices\":[{\"approvals\":[{\"approver\":{\"type\":\"group\",\"group_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":2147483647}],\"label\":\"sample\",\"later\":true,\"needs\":[{\"kind\":\"secret\"}],\"verdict\":[\"sample\"]}],\"edits\":-123456789,\"id\":\"00000000-0000-0000-0000-000000000000\",\"state\":\"needs_choice\",\"task_keys\":[\"sample\"],\"text\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .yggdrasil()
                .changes()
                .instructions()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.InstructRequest.class,
                                "{\"text\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions"),
                mock.requests);
    }

    @Test
    void choose() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"at\":\"2024-03-15T10:30:45.123+02:00\",\"by\":\"00000000-0000-0000-0000-000000000000\",\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"choices\":[{\"approvals\":[{\"approver\":{\"type\":\"group\",\"group_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"},\"fact\":{\"condition\":{\"type\":\"external\"},\"items\":[\"sample\"]},\"reason\":\"sample\",\"rule_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"rule_version\":2147483647}],\"label\":\"sample\",\"later\":true,\"needs\":[{\"kind\":\"secret\"}],\"verdict\":[\"sample\"]}],\"edits\":-123456789,\"id\":\"00000000-0000-0000-0000-000000000000\",\"state\":\"needs_choice\",\"task_keys\":[\"sample\"],\"text\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .yggdrasil()
                .changes()
                .instructions()
                .choose(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ChooseRequest.class,
                                "{\"choice\":-2147483648}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions/3fa85f64-5717-4562-b3fc-2c963f66afa6/choose"),
                mock.requests);
    }
}
