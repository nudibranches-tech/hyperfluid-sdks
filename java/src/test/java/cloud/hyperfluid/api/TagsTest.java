// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class TagsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"tags\":[{\"kinds\":[{\"count\":-9007199254740993,\"kind\":\"virtual_machine\"}],\"tag\":\"sample\",\"total\":9007199254740993}],\"truncated\":true}");
        mock.client.tags().list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags"),
                mock.requests);
    }

    @Test
    void listResources() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"id\":\"sample\",\"kind\":\"saved_query\",\"name\":\"sample\",\"scheduled\":true,\"tags\":[\"sample\"]}]}");
        mock.client
                .tags()
                .listResources(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags/resources"),
                mock.requests);
    }

    @Test
    void rewrite() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"dry_run\":false,\"skipped\":[{\"count\":-9007199254740993,\"kind\":\"airflow\"}],\"updated\":[{\"count\":9007199254740993,\"kind\":\"backup_target\"}]}");
        mock.client
                .tags()
                .rewrite(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.TagRewriteRequest.class,
                                "{\"action\":\"merge\",\"from\":[\"sample\"]}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags/rewrite"),
                mock.requests);
    }
}
