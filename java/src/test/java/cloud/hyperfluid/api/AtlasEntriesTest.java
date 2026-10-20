// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AtlasEntriesTest {

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"expected_revision\":9007199254740993,\"kind\":\"progress\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_id\":\"00000000-0000-0000-0000-000000000000\",\"revision\":9007199254740993,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .atlas()
                .entries()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AtlasSaveEntry.class,
                                "{\"expected_revision\":9007199254740993,\"kind\":\"progress\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listHistory() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"content\":{\"expected_revision\":9007199254740993,\"kind\":\"collection\"},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"revision\":9007199254740993}]");
        mock.client
                .atlas()
                .entries()
                .listHistory(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6/history"),
                mock.requests);
    }
}
