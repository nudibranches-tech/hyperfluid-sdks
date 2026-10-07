// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class FakerDeleteTableTest {

    @Test
    void deleteDataContainerFakerTable() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .fakerDeleteTable()
                .deleteDataContainerFakerTable(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
