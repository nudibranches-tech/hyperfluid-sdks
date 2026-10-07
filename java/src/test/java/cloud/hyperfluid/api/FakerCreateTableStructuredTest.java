// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class FakerCreateTableStructuredTest {

    @Test
    void createFakerTableStructured() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_container_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"fields\":[{\"field_type\":\"sample\",\"name\":\"sample\"}],\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .fakerCreateTableStructured()
                .createFakerTableStructured(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateFakerTableStructuredRequest.class,
                                "{\"fields\":[{\"field_type\":\"sample\",\"name\":\"sample\"}],\"table_name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/structured"),
                mock.requests);
    }
}
