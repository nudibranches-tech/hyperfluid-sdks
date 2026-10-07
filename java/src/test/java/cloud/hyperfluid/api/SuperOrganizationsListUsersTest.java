// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SuperOrganizationsListUsersTest {

    @Test
    void listOrganizationUsers() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"email\":\"alice@example.com\",\"first_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"last_name\":\"sample\",\"roles\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_system\":true,\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]}]");
        mock.client
                .superOrganizationsListUsers()
                .listOrganizationUsers(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users"),
                mock.requests);
    }
}
