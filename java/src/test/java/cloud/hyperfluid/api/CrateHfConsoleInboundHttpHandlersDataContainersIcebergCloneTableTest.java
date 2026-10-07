// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableTest {

    @Test
    void tablesCloneDataContainerIceberg() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .crateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTable()
                .tablesCloneDataContainerIceberg(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CloneIcebergTableRequestBody.class,
                                "{\"source_schema_name\":\"sample\",\"source_table_name\":\"sample\",\"target_schema_name\":\"sample\",\"target_table_name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/clone"),
                mock.requests);
    }
}
