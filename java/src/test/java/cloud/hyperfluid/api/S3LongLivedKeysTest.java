// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class S3LongLivedKeysTest {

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
