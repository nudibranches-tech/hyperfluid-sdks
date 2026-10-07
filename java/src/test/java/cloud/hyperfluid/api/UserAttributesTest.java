// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class UserAttributesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"users\":[{\"attributes\":[\"sample\"],\"user_id\":\"00000000-0000-0000-0000-000000000000\"}]}");
        mock.client
                .userAttributes()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-attributes"),
                mock.requests);
    }

    @Test
    void listOrganizationUserAttributes() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"attributes\":[\"sample\"]}");
        mock.client
                .userAttributes()
                .listOrganizationUserAttributes(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"),
                mock.requests);
    }

    @Test
    void updateOrganizationUserAttributes() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .userAttributes()
                .updateOrganizationUserAttributes(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetUserAttributesRequest.class,
                                "{\"attributes\":[\"sample\"]}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"),
                mock.requests);
    }

    @Test
    void createOrganizationUserAttribute() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .userAttributes()
                .createOrganizationUserAttribute(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AddUserAttributeRequest.class,
                                "{\"attribute\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"),
                mock.requests);
    }

    @Test
    void deleteOrganizationUserAttribute() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .userAttributes()
                .deleteOrganizationUserAttribute(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "attribute");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes/attribute"),
                mock.requests);
    }
}
