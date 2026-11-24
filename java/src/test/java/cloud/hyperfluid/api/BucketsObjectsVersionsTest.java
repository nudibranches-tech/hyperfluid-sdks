// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class BucketsObjectsVersionsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"common_prefixes\":[\"sample\"],\"is_truncated\":true,\"prefix\":\"sample\",\"versions\":[{\"is_delete_marker\":true,\"is_latest\":true,\"key\":\"sample\",\"last_modified\":\"sample\",\"version_id\":\"sample\"}]}");
        mock.client
                .buckets()
                .objects()
                .versions()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name");
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/objects/versions"),
                mock.requests);
    }
}
