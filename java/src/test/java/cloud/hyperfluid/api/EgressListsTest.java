// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class EgressListsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"attached_by\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"inherit\":false,\"items\":[{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":true,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":false,\"rule\":{},\"status\":\"proposed\"}],\"name\":\"sample\",\"resource_version\":\"sample\"}]");
        mock.client
                .egress()
                .lists()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"attached_by\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"inherit\":false,\"items\":[{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":true,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":false,\"rule\":{},\"status\":\"proposed\"}],\"name\":\"sample\",\"resource_version\":\"sample\"}");
        mock.client
                .egress()
                .lists()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateEgressListRequest.class,
                                "{\"rules\":[{}]}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"attached_by\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"inherit\":false,\"items\":[{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":true,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":false,\"rule\":{},\"status\":\"proposed\"}],\"name\":\"sample\",\"resource_version\":\"sample\"}");
        mock.client
                .egress()
                .lists()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "list_name");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"attached_by\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"inherit\":false,\"items\":[{\"destination\":\"sample\",\"held_by_environment\":true,\"held_by_organization\":true,\"key\":\"sample\",\"list\":\"sample\",\"offered_by_platform\":false,\"rule\":{},\"status\":\"proposed\"}],\"name\":\"sample\",\"resource_version\":\"sample\"}");
        mock.client
                .egress()
                .lists()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "list_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateEgressListRequest.class,
                                "{\"rules\":[{}]}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .egress()
                .lists()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "list_name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name"),
                mock.requests);
    }

    @Test
    void retrieveImpact() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"attached\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"count\":123456789}");
        mock.client
                .egress()
                .lists()
                .retrieveImpact(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "list_name");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name/impact"),
                mock.requests);
    }
}
