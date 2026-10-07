// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class HandlersTest {

    @Test
    void deleteDataContainer() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .handlers()
                .deleteDataContainer(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("DELETE /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void createOrganizationUser() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"email\":\"alice@example.com\",\"first_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"last_name\":\"sample\"}");
        mock.client
                .handlers()
                .createOrganizationUser(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AddUser.class,
                                "{\"email\":\"alice@example.com\"}"));
        assertEquals(
                List.of("POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users"),
                mock.requests);
    }

    @Test
    void deleteOrganizationUser() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .handlers()
                .deleteOrganizationUser(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void createUser() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"email\":\"alice@example.com\",\"first_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"last_name\":\"sample\"}");
        mock.client
                .handlers()
                .createUser(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateUser.class,
                                "{\"email\":\"alice@example.com\",\"first_name\":\"sample\",\"last_name\":\"sample\",\"oauth_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"));
        assertEquals(List.of("POST /api/v1/users"), mock.requests);
    }
}
