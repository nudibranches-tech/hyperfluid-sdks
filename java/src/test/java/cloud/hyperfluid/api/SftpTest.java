// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SftpTest {

    @Test
    void listHarborSftpAccounts() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"access\":\"read_only\",\"authorized_keys\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"fingerprint\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_type\":\"sample\",\"public_key\":\"sample\"}],\"bucket\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"login\":\"sample\",\"prefix\":\"sample\",\"service_account_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"source_restriction_unenforceable\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]");
        mock.client
                .sftp()
                .listHarborSftpAccounts(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts"),
                mock.requests);
    }

    @Test
    void createHarborSftpAccount() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"access\":\"read_only\",\"authorized_keys\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"fingerprint\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_type\":\"sample\",\"public_key\":\"sample\"}],\"bucket\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"login\":\"sample\",\"prefix\":\"sample\",\"service_account_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"source_restriction_unenforceable\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .sftp()
                .createHarborSftpAccount(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateSftpAccountRequest.class,
                                "{\"access\":\"read_only\",\"authorized_keys\":[{\"public_key\":\"sample\"}],\"bucket\":\"sample\",\"login\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts"),
                mock.requests);
    }

    @Test
    void retrieveHarborSftpAccount() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"access\":\"read_only\",\"authorized_keys\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"fingerprint\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_type\":\"sample\",\"public_key\":\"sample\"}],\"bucket\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"login\":\"sample\",\"prefix\":\"sample\",\"service_account_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"source_restriction_unenforceable\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .sftp()
                .retrieveHarborSftpAccount(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteHarborSftpAccount() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .sftp()
                .deleteHarborSftpAccount(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateHarborSftpAccount() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"access\":\"read_only\",\"authorized_keys\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"fingerprint\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_type\":\"sample\",\"public_key\":\"sample\"}],\"bucket\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"login\":\"sample\",\"prefix\":\"sample\",\"service_account_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"source_restriction_unenforceable\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .sftp()
                .updateHarborSftpAccount(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PatchSftpAccountRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void createHarborSftpAccountKey() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"fingerprint\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"key_type\":\"sample\",\"public_key\":\"sample\"}");
        mock.client
                .sftp()
                .createHarborSftpAccountKey(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SftpKeyInput.class,
                                "{\"public_key\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/keys"),
                mock.requests);
    }

    @Test
    void deleteHarborSftpAccountKey() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .sftp()
                .deleteHarborSftpAccountKey(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/keys/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listHarborSftpBuckets() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"bucket\":\"sample\",\"source_restrictions_enforceable\":false,\"zone_id\":\"sample\"}]");
        mock.client
                .sftp()
                .listHarborSftpBuckets(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sftp-buckets"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"public_exposure_available\":false,\"zones\":[{\"conditions\":[{\"status\":\"sample\",\"type\":\"sample\"}],\"downloads_need_small_reads\":false,\"enabled\":true,\"host_key_fingerprints\":[\"sample\"],\"host_keys_scannable\":true,\"source_restrictions_enforceable\":false,\"zone_id\":\"sample\"}]}");
        mock.client
                .sftp()
                .retrieve(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/sftp"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"public_exposure_available\":false,\"zones\":[{\"conditions\":[{\"status\":\"sample\",\"type\":\"sample\"}],\"downloads_need_small_reads\":false,\"enabled\":true,\"host_key_fingerprints\":[\"sample\"],\"host_keys_scannable\":true,\"source_restrictions_enforceable\":false,\"zone_id\":\"sample\"}]}");
        mock.client
                .sftp()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PatchSftpSettingsRequest.class,
                                "{\"exposure\":\"tcp_route\"}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/sftp"),
                mock.requests);
    }
}
