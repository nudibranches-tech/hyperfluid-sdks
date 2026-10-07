// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class TrinoConnectorsTest {

    @Test
    void listOrganizationTrinoConnectors() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"connector_kind\":\"sample\",\"docs_url\":\"sample\",\"family\":\"sample\",\"params_schema\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"supports_managed_credentials\":true}]");
        mock.client
                .trinoConnectors()
                .listOrganizationTrinoConnectors(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/trino/connectors"),
                mock.requests);
    }
}
