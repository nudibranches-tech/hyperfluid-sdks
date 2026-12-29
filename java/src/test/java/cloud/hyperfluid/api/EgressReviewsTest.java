// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class EgressReviewsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"harbor_id\":\"sample\",\"harbor_slug\":\"sample\",\"item\":{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":false,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":false,\"rule\":{},\"status\":\"proposed\"},\"list_name\":\"sample\"}]");
        mock.client
                .egress()
                .reviews()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews"),
                mock.requests);
    }

    @Test
    void accept() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":false,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":true,\"rule\":{},\"status\":\"refused\"}");
        mock.client
                .egress()
                .reviews()
                .accept(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "list_name",
                        "item_key",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AcceptEgressItemRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/accept"),
                mock.requests);
    }

    @Test
    void escalate() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":false,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":true,\"rule\":{},\"status\":\"refused\"}");
        mock.client
                .egress()
                .reviews()
                .escalate(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "list_name",
                        "item_key",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.EscalateEgressItemRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/escalate"),
                mock.requests);
    }

    @Test
    void refuse() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":false,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":true,\"rule\":{},\"status\":\"refused\"}");
        mock.client
                .egress()
                .reviews()
                .refuse(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "list_name",
                        "item_key",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.RefuseEgressItemRequest.class,
                                "{\"comment\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/reviews/3fa85f64-5717-4562-b3fc-2c963f66afa6/list_name/item_key/refuse"),
                mock.requests);
    }
}
