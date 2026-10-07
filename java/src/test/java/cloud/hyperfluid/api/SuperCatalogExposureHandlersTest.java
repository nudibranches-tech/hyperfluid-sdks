// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SuperCatalogExposureHandlersTest {

    @Test
    void retrieveDataDockCatalogExposure() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"exposed_tables\":-2147483648,\"exposure_mode\":\"all\",\"tables\":[{\"column_count\":123456789,\"exposed\":false,\"schema_name\":\"sample\",\"table_name\":\"sample\"}],\"total_tables\":123456789}");
        mock.client
                .superCatalogExposureHandlers()
                .retrieveDataDockCatalogExposure(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "catalog_name");
        assertEquals(
                List.of(
                        "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name/exposure"),
                mock.requests);
    }

    @Test
    void updateDataDockCatalogExposure() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .superCatalogExposureHandlers()
                .updateDataDockCatalogExposure(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "catalog_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateCatalogExposureRequestBody.class,
                                "{\"exposure_mode\":\"selected\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name/exposure"),
                mock.requests);
    }
}
