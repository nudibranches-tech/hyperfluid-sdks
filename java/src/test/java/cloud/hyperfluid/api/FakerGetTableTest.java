// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class FakerGetTableTest {

    @Test
    void retrieveDataContainerFakerTable() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"fields\":[{\"field_type\":\"sample\",\"name\":\"sample\"}],\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}}");
        mock.client
                .fakerGetTable()
                .retrieveDataContainerFakerTable(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
