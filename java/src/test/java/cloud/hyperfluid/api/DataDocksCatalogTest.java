// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DataDocksCatalogTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"catalogs\":[{\"catalog_name\":\"sample\",\"schemas\":[{\"schema_name\":\"sample\",\"tables\":[{\"catalog_name\":\"sample\",\"columns\":[{\"data_type\":\"Timestamp\",\"name\":\"sample\"}],\"schema_name\":\"sample\",\"table_name\":\"sample\"}]}]}]}");
        mock.client
                .dataDocks()
                .catalog()
                .retrieve(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalog"),
                mock.requests);
    }

    @Test
    void refresh() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .dataDocks()
                .catalog()
                .refresh(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalog/refresh"),
                mock.requests);
    }
}
