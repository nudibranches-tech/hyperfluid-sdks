// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SuperCatalogHandlersTest {

    @Test
    void listDataDockCatalogs() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "[{\"kind\":\"sample\",\"name\":\"sample\"}]");
        mock.client
                .superCatalogHandlers()
                .listDataDockCatalogs(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs"),
                mock.requests);
    }

    @Test
    void createDataDockCatalog() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"catalog_name\":\"sample\",\"data_dock_slug\":\"sample\"}");
        mock.client
                .superCatalogHandlers()
                .createDataDockCatalog(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateDataDockCatalogRequest.class,
                                "{\"kind\":\"Tpcds\",\"name\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs"),
                mock.requests);
    }

    @Test
    void deleteDataDockCatalog() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .superCatalogHandlers()
                .deleteDataDockCatalog(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "catalog_name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name"),
                mock.requests);
    }

    @Test
    void updateDataDockCatalog() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"kind\":\"sample\",\"name\":\"sample\"}");
        mock.client
                .superCatalogHandlers()
                .updateDataDockCatalog(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "catalog_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PatchDataDockCatalogRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name"),
                mock.requests);
    }
}
