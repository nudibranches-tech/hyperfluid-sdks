// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class IcebergGetSchemasTest {

    @Test
    void listDataContainerIcebergSchemas() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"cdc_enabled\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"creator_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"location\":\"sample\",\"medallion_tier\":\"sample\",\"schema_name\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]");
        mock.client
                .icebergGetSchemas()
                .listDataContainerIcebergSchemas(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas"),
                mock.requests);
    }
}
