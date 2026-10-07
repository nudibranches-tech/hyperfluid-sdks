// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class FakerCreateSchemaTest {

    @Test
    void createDataContainerFakerSchema() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_container_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .fakerCreateSchema()
                .createDataContainerFakerSchema(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateFakerSchemaRequest.class,
                                "{\"description\":\"sample\",\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas"),
                mock.requests);
    }
}
