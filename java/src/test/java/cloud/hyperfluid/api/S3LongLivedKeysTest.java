// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class S3LongLivedKeysTest {

    @Test
    void listHarborS3Keys() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"access_key_id\":\"sample\",\"active\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_generated\":false,\"is_platform_managed\":true,\"key_epoch\":-123456789,\"permissions\":[\"sample\"],\"scopes\":[\"sample\"],\"subject\":\"sample\",\"tenant\":\"sample\"}]");
        mock.client
                .s3LongLivedKeys()
                .listHarborS3Keys(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys"),
                mock.requests);
    }

    @Test
    void createHarborS3Key() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"access_key_id\":\"sample\",\"endpoint\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"key_epoch\":123456789,\"region\":\"sample\",\"secret_access_key\":\"sample\",\"tenant\":\"sample\"}");
        mock.client
                .s3LongLivedKeys()
                .createHarborS3Key(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.IssueS3KeyRequest.class,
                                "{\"service_account_id\":\"00000000-0000-0000-0000-000000000000\"}"));
        assertEquals(
                List.of("POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys"),
                mock.requests);
    }

    @Test
    void revokeS3Key() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"also_revoked\":[\"sample\"],\"effective_within_seconds\":123456789,\"id\":\"00000000-0000-0000-0000-000000000000\",\"revoked_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .s3LongLivedKeys()
                .revokeS3Key(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void createHarborScopedS3Key() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"access_key_id\":\"sample\",\"endpoint\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"key_epoch\":123456789,\"permissions\":[\"sample\"],\"region\":\"sample\",\"scopes\":[\"sample\"],\"secret_access_key\":\"sample\",\"service_account_client_id\":\"sample\",\"service_account_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"tenant\":\"sample\"}");
        mock.client
                .s3LongLivedKeys()
                .createHarborScopedS3Key(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.IssueScopedS3KeyRequest.class,
                                "{\"permissions\":[\"sample\"],\"scopes\":[{\"bucket\":\"sample\"}]}"));
        assertEquals(
                List.of("POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/scoped-s3-keys"),
                mock.requests);
    }
}
