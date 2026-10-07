// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class IcebergCreateIcebergDataContainerTest {

    @Test
    void createIcebergDataContainer() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"sample\",\"name\":\"sample\"}");
        mock.client
                .icebergCreateIcebergDataContainer()
                .createIcebergDataContainer(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateIcebergDataContainerRequestBody.class,
                                "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"s3_bucket\":\"sample\"}"));
        assertEquals(List.of("POST /api/v1/data-containers/iceberg"), mock.requests);
    }
}
