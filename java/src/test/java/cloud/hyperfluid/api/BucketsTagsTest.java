// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class BucketsTagsTest {

    @Test
    void update() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"managed\":true}");
        mock.client
                .buckets()
                .tags()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetBucketTagsRequest.class,
                                "{\"tags\":[{\"key\":\"sample\",\"value\":\"sample\"}]}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/tags"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .buckets()
                .tags()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "bucket_name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/tags"),
                mock.requests);
    }
}
