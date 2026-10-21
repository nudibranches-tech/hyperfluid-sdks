// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SecuritySettingsTest {

    @Test
    void getDataDockSecuritySettingsHandler() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"column_label_matching\":false,\"contextual_restrictions_enabled\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"read_only_mode\":false,\"rls_enabled_catalogs\":[\"sample\"],\"rls_enabled_schemas\":[\"sample\"],\"rls_enabled_tables\":[\"sample\"],\"rls_label_column\":\"sample\",\"sensitivity_enforcement\":true,\"table_label_matching\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .security()
                .settings()
                .getDataDockSecuritySettingsHandler(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"),
                mock.requests);
    }

    @Test
    void updateDataDockSecuritySettingsHandler() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"column_label_matching\":false,\"contextual_restrictions_enabled\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"read_only_mode\":false,\"rls_enabled_catalogs\":[\"sample\"],\"rls_enabled_schemas\":[\"sample\"],\"rls_enabled_tables\":[\"sample\"],\"rls_label_column\":\"sample\",\"sensitivity_enforcement\":true,\"table_label_matching\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .security()
                .settings()
                .updateDataDockSecuritySettingsHandler(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateDataDockSecuritySettingsBody.class,
                                "{}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"),
                mock.requests);
    }

    @Test
    void getOrgSecuritySettingsHandler() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"office_hours_enabled\":true,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"zero_trust_mode\":false}");
        mock.client
                .security()
                .settings()
                .getOrgSecuritySettingsHandler(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"),
                mock.requests);
    }

    @Test
    void updateOrgSecuritySettingsHandler() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"office_hours_enabled\":true,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"zero_trust_mode\":false}");
        mock.client
                .security()
                .settings()
                .updateOrgSecuritySettingsHandler(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateOrgSecuritySettingsBody.class, "{}"));
        assertEquals(
                List.of("PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"),
                mock.requests);
    }
}
