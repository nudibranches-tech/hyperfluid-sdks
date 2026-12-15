// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilChangesPlanTest {

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"doc\":{\"change_slug\":\"sample\",\"data\":[{\"entity\":\"sample\",\"node\":\"sample\",\"op\":\"retype_field\"}],\"edges\":[{\"from\":\"sample\",\"op\":\"add\",\"to\":\"sample\",\"type\":\"stores_in\"}],\"tasks\":[{\"key\":\"sample\",\"kind\":\"migrate\",\"node\":\"sample\",\"title\":\"sample\"}],\"touched\":[{\"items\":[{\"key\":\"sample\",\"op\":\"add\"}],\"layers\":[\"code\"],\"node\":\"sample\"}],\"v\":-2147483648},\"hash\":\"sample\",\"invariants\":[{\"findings\":[{\"message\":\"sample\",\"node\":\"sample\",\"refs\":[\"sample\"]}],\"id\":\"I2\",\"status\":\"pass\"}],\"notes\":[{\"about\":[\"sample\"],\"id\":\"sample\",\"source\":\"ai\",\"text\":\"sample\"}],\"plan_id\":\"00000000-0000-0000-0000-000000000000\",\"revision\":123456789,\"scope\":\"cross_boundary\",\"source\":\"ai\",\"stale\":false,\"tasks\":[{\"executor\":{\"kind\":\"human\"},\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key\":\"sample\",\"status\":\"cancelled\"}]}");
        mock.client
                .yggdrasil()
                .changes()
                .plan()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.EditPlanRequest.class,
                                "{\"doc\":{\"change_slug\":\"sample\",\"data\":[{\"entity\":\"sample\",\"node\":\"sample\",\"op\":\"add_field\"}],\"edges\":[{\"from\":\"sample\",\"op\":\"remove\",\"to\":\"sample\",\"type\":\"stores_in\"}],\"tasks\":[{\"key\":\"sample\",\"kind\":\"migrate\",\"node\":\"sample\",\"title\":\"sample\"}],\"touched\":[{\"items\":[{\"key\":\"sample\",\"op\":\"remove\"}],\"layers\":[\"functional\"],\"node\":\"sample\"}],\"v\":123456789},\"expected_hash\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/plan"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "text/event-stream",
                        "data:"
                            + " {\"type\":\"capability\",\"purpose\":\"sample\",\"slug\":\"sample\",\"title\":\"sample\"}\n\n");
        try (var stream =
                mock.client
                        .yggdrasil()
                        .changes()
                        .plan()
                        .create(
                                java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                PerseidMock.decode(
                                        cloud.hyperfluid.models.GeneratePlanRequest.class, "{}"))) {
            stream.forEach(event -> {});
        }
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/plan"),
                mock.requests);
    }

    @Test
    void keep() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"doc\":{\"change_slug\":\"sample\",\"data\":[{\"entity\":\"sample\",\"node\":\"sample\",\"op\":\"retype_field\"}],\"edges\":[{\"from\":\"sample\",\"op\":\"add\",\"to\":\"sample\",\"type\":\"stores_in\"}],\"tasks\":[{\"key\":\"sample\",\"kind\":\"migrate\",\"node\":\"sample\",\"title\":\"sample\"}],\"touched\":[{\"items\":[{\"key\":\"sample\",\"op\":\"add\"}],\"layers\":[\"code\"],\"node\":\"sample\"}],\"v\":-2147483648},\"hash\":\"sample\",\"invariants\":[{\"findings\":[{\"message\":\"sample\",\"node\":\"sample\",\"refs\":[\"sample\"]}],\"id\":\"I2\",\"status\":\"pass\"}],\"notes\":[{\"about\":[\"sample\"],\"id\":\"sample\",\"source\":\"ai\",\"text\":\"sample\"}],\"plan_id\":\"00000000-0000-0000-0000-000000000000\",\"revision\":123456789,\"scope\":\"cross_boundary\",\"source\":\"ai\",\"stale\":false,\"tasks\":[{\"executor\":{\"kind\":\"human\"},\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key\":\"sample\",\"status\":\"cancelled\"}]}");
        mock.client
                .yggdrasil()
                .changes()
                .plan()
                .keep(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/plan/keep"),
                mock.requests);
    }
}
