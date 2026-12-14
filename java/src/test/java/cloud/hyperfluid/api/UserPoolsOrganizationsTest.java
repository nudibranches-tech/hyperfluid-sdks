// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class UserPoolsOrganizationsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"domains\":[{\"name\":\"sample\",\"verification_record_name\":\"sample\",\"verification_record_value\":\"sample\",\"verified\":false}],\"id\":\"sample\",\"members\":9007199254740993,\"name\":\"sample\",\"policies\":{\"mfa_required\":true,\"sso_required\":true},\"slug\":\"sample\"}],\"total\":9007199254740993}");
        mock.client
                .userPools()
                .organizations()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "pool_name");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"domains\":[{\"name\":\"sample\",\"verification_record_name\":\"sample\",\"verification_record_value\":\"sample\",\"verified\":true}],\"id\":\"sample\",\"members\":9007199254740993,\"name\":\"sample\",\"policies\":{\"mfa_required\":false,\"sso_required\":true},\"slug\":\"sample\"}");
        mock.client
                .userPools()
                .organizations()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "pool_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.OrganizationCreate.class,
                                "{\"name\":\"sample\",\"slug\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"domains\":[{\"name\":\"sample\",\"verification_record_name\":\"sample\",\"verification_record_value\":\"sample\",\"verified\":true}],\"id\":\"sample\",\"members\":9007199254740993,\"name\":\"sample\",\"policies\":{\"mfa_required\":false,\"sso_required\":true},\"slug\":\"sample\"}");
        mock.client
                .userPools()
                .organizations()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "pool_name",
                        "org_id");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .userPools()
                .organizations()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "pool_name",
                        "org_id");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"domains\":[{\"name\":\"sample\",\"verification_record_name\":\"sample\",\"verification_record_value\":\"sample\",\"verified\":true}],\"id\":\"sample\",\"members\":9007199254740993,\"name\":\"sample\",\"policies\":{\"mfa_required\":false,\"sso_required\":true},\"slug\":\"sample\"}");
        mock.client
                .userPools()
                .organizations()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "pool_name",
                        "org_id",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CustomerOrganizationUpdate.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id"),
                mock.requests);
    }

    @Test
    void updateConnection() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"domains\":[{\"name\":\"sample\",\"verification_record_name\":\"sample\",\"verification_record_value\":\"sample\",\"verified\":true}],\"id\":\"sample\",\"members\":9007199254740993,\"name\":\"sample\",\"policies\":{\"mfa_required\":false,\"sso_required\":true},\"slug\":\"sample\"}");
        mock.client
                .userPools()
                .organizations()
                .updateConnection(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "pool_name",
                        "org_id",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.OrganizationConnectionSpec.class,
                                "{\"client_id\":\"sample\",\"client_secret\":\"sample\",\"display_name\":\"sample\",\"preset\":\"Microsoft\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/connection"),
                mock.requests);
    }

    @Test
    void deleteConnection() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"domains\":[{\"name\":\"sample\",\"verification_record_name\":\"sample\",\"verification_record_value\":\"sample\",\"verified\":true}],\"id\":\"sample\",\"members\":9007199254740993,\"name\":\"sample\",\"policies\":{\"mfa_required\":false,\"sso_required\":true},\"slug\":\"sample\"}");
        mock.client
                .userPools()
                .organizations()
                .deleteConnection(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "pool_name",
                        "org_id");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/connection"),
                mock.requests);
    }

    @Test
    void verifyDomain() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"domains\":[{\"name\":\"sample\",\"verification_record_name\":\"sample\",\"verification_record_value\":\"sample\",\"verified\":true}],\"id\":\"sample\",\"members\":9007199254740993,\"name\":\"sample\",\"policies\":{\"mfa_required\":false,\"sso_required\":true},\"slug\":\"sample\"}");
        mock.client
                .userPools()
                .organizations()
                .verifyDomain(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "pool_name",
                        "org_id",
                        "domain");
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-pools/pool_name/organizations/org_id/domains/domain/verify"),
                mock.requests);
    }
}
