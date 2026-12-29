// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ManagedPostgresqlIdentityLoginTest {

    @Test
    void retrieveOrganizationManagedPostgresqlIdentityLogin() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allowed_by_rule\":false,\"available\":true,\"database\":\"sample\",\"enabled\":true,\"endpoints\":[{\"host\":\"sample\",\"kind\":\"internal\",\"port\":123456789,\"tls_server_name\":\"sample\"}],\"oauth_client_id\":\"sample\",\"oauth_issuer\":\"sample\",\"oauth_scope\":\"sample\",\"preparing\":true,\"revocation_stale\":false,\"role_state\":\"ready\",\"temporary_password\":{\"available\":false,\"max_minutes\":2147483647,\"state\":\"pending\"}}");
        mock.client
                .managedPostgresqlIdentityLogin()
                .retrieveOrganizationManagedPostgresqlIdentityLogin(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login"),
                mock.requests);
    }

    @Test
    void updateOrganizationManagedPostgresqlIdentityLoginEnrollment() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allowed_by_rule\":false,\"available\":true,\"database\":\"sample\",\"enabled\":true,\"endpoints\":[{\"host\":\"sample\",\"kind\":\"internal\",\"port\":123456789,\"tls_server_name\":\"sample\"}],\"oauth_client_id\":\"sample\",\"oauth_issuer\":\"sample\",\"oauth_scope\":\"sample\",\"preparing\":true,\"revocation_stale\":false,\"role_state\":\"ready\",\"temporary_password\":{\"available\":false,\"max_minutes\":2147483647,\"state\":\"pending\"}}");
        mock.client
                .managedPostgresqlIdentityLogin()
                .updateOrganizationManagedPostgresqlIdentityLoginEnrollment(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.EnrollIdentityLoginRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/enrollment"),
                mock.requests);
    }

    @Test
    void deleteOrganizationManagedPostgresqlIdentityLoginEnrollment() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .managedPostgresqlIdentityLogin()
                .deleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/enrollment"),
                mock.requests);
    }

    @Test
    void updateOrganizationManagedPostgresqlIdentityLoginPassword() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allowed_by_rule\":false,\"available\":true,\"database\":\"sample\",\"enabled\":true,\"endpoints\":[{\"host\":\"sample\",\"kind\":\"internal\",\"port\":123456789,\"tls_server_name\":\"sample\"}],\"oauth_client_id\":\"sample\",\"oauth_issuer\":\"sample\",\"oauth_scope\":\"sample\",\"preparing\":true,\"revocation_stale\":false,\"role_state\":\"ready\",\"temporary_password\":{\"available\":false,\"max_minutes\":2147483647,\"state\":\"pending\"}}");
        mock.client
                .managedPostgresqlIdentityLogin()
                .updateOrganizationManagedPostgresqlIdentityLoginPassword(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.IssueTemporaryPasswordRequest.class,
                                "{\"password_id\":\"00000000-0000-0000-0000-000000000000\",\"scram_verifier\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/password"),
                mock.requests);
    }

    @Test
    void revokeManagedPostgresqlTemporaryPassword() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .managedPostgresqlIdentityLogin()
                .revokeManagedPostgresqlTemporaryPassword(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/password"),
                mock.requests);
    }
}
