// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class IcebergCreateTableTest {

    @Test
    void createDataContainerIcebergTable() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"creator_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ddl_statement\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"schema_id\":\"00000000-0000-0000-0000-000000000000\",\"table_name\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .icebergCreateTable()
                .createDataContainerIcebergTable(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateIcebergTableMetadataRequest.class,
                                "{\"description\":\"sample\",\"schema_id\":\"00000000-0000-0000-0000-000000000000\",\"table_name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables"),
                mock.requests);
    }
}
