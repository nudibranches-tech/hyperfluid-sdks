// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class IcebergDeleteSchemaTest {

    @Test
    void deleteDataContainerIcebergSchema() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .icebergDeleteSchema()
                .deleteDataContainerIcebergSchema(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "schema_name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/schema_name"),
                mock.requests);
    }
}
