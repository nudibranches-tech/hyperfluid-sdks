// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class UserPoolsOrganizationsMembersTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"connections\":[\"sample\"],\"roles\":[\"sample\"],\"user_id\":\"sample\"}],\"total\":9007199254740993}");
        mock.client
                .userPools()
                .organizations()
                .members()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "pool_name",
                        "org_id");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/members"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .userPools()
                .organizations()
                .members()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "pool_name",
                        "org_id",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.MemberAdd.class,
                                "{\"user_id\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/members"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .userPools()
                .organizations()
                .members()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "pool_name",
                        "org_id",
                        "user_id");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/members/user_id"),
                mock.requests);
    }

    @Test
    void updateRoles() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .userPools()
                .organizations()
                .members()
                .updateRoles(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "pool_name",
                        "org_id",
                        "user_id",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.MemberRoles.class,
                                "{\"roles\":[\"sample\"]}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/members/user_id/roles"),
                mock.requests);
    }
}
