// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsScmCredentialTest {

    @Test
    void updateDevWorkstationScmCredential() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_user_id\":\"sample\",\"preview_ports\":[123456789],\"repo_ref\":\"sample\",\"repo_url\":\"sample\",\"repositories\":[{\"dir\":\"sample\",\"is_primary\":false,\"provider\":\"sample\",\"repo_ref\":\"sample\",\"url\":\"sample\"}],\"status\":{\"phase\":\"sample\"}}");
        mock.client
                .devWorkstationsScmCredential()
                .updateDevWorkstationScmCredential(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ReplaceWorkstationScmCredentialRequest
                                        .class,
                                "{\"scm_secret_id\":\"00000000-0000-0000-0000-000000000000\"}"));
        assertEquals(
                List.of(
                        "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential"),
                mock.requests);
    }

    @Test
    void checkHealth() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"can_rotate_in_place\":false,\"checked_at\":\"2024-03-15T10:30:45.123+02:00\",\"provider\":\"sample\",\"refresh_observed\":true,\"remint_observed\":false,\"restart_observed\":false,\"source\":\"minted\",\"state\":\"expired\"}");
        mock.client
                .devWorkstationsScmCredential()
                .checkHealth(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/health"),
                mock.requests);
    }

    @Test
    void refreshScmCredential() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"requested_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .devWorkstationsScmCredential()
                .refreshScmCredential(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.RefreshWorkstationScmCredentialRequest
                                        .class,
                                "{}"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/refresh"),
                mock.requests);
    }

    @Test
    void scmCredentialRestartDevWorkstation() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"requested_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .devWorkstationsScmCredential()
                .scmCredentialRestartDevWorkstation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/restart"),
                mock.requests);
    }

    @Test
    void verifyScmToken() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"login_changed\":false,\"missing_scopes\":[\"sample\"],\"state\":\"valid\"}");
        mock.client
                .devWorkstationsScmCredential()
                .verifyScmToken(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.VerifyScmTokenRequest.class,
                                "{\"token\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/scm-credential/verify"),
                mock.requests);
    }
}
