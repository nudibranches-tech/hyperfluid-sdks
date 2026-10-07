// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class S3SessionsTest {

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"access_key_id\":\"sample\",\"endpoint\":\"sample\",\"internal_endpoint\":\"sample\",\"region\":\"sample\",\"secret_access_key\":\"sample\",\"session_token\":\"sample\",\"tenant\":\"sample\"}");
        mock.client
                .s3Sessions()
                .create(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-sessions"),
                mock.requests);
    }
}
