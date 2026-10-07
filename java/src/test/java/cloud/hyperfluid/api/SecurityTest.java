// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SecurityTest {

    @Test
    void retrieveContextProvider() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"provider_type\":\"sample\",\"sync_interval_seconds\":-123456789,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .security()
                .retrieveContextProvider(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateContextProvider() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"provider_type\":\"sample\",\"sync_interval_seconds\":-123456789,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .security()
                .updateContextProvider(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateContextProviderBody.class, "{}"));
        assertEquals(
                List.of("PUT /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteContextProvider() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .security()
                .deleteContextProvider(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("DELETE /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void syncContextProvider() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .security()
                .syncContextProvider(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("POST /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6/sync"),
                mock.requests);
    }

    @Test
    void retrieveContextualRestriction() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_selector\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"priority\":-2147483648,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_requirement\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}");
        mock.client
                .security()
                .retrieveContextualRestriction(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateContextualRestriction() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_selector\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"priority\":-2147483648,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_requirement\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}");
        mock.client
                .security()
                .updateContextualRestriction(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateContextualRestrictionBody.class,
                                "{}"));
        assertEquals(
                List.of("PUT /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteContextualRestriction() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .security()
                .deleteContextualRestriction(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void getDataDockSecuritySettingsHandler() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"column_label_matching\":false,\"contextual_restrictions_enabled\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"read_only_mode\":true,\"rls_enabled_catalogs\":[\"sample\"],\"rls_enabled_schemas\":[\"sample\"],\"rls_enabled_tables\":[\"sample\"],\"rls_label_column\":\"sample\",\"sensitivity_enforcement\":false,\"table_label_matching\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .security()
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
                        "{\"column_label_matching\":false,\"contextual_restrictions_enabled\":true,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"read_only_mode\":true,\"rls_enabled_catalogs\":[\"sample\"],\"rls_enabled_schemas\":[\"sample\"],\"rls_enabled_tables\":[\"sample\"],\"rls_label_column\":\"sample\",\"sensitivity_enforcement\":false,\"table_label_matching\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .security()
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
    void listOrgContextProviders() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"providers\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"provider_type\":\"sample\",\"sync_interval_seconds\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}");
        mock.client
                .security()
                .listOrgContextProviders(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/context-providers"),
                mock.requests);
    }

    @Test
    void createOrgContextProvider() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":true,\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"provider_type\":\"sample\",\"sync_interval_seconds\":-123456789,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .security()
                .createOrgContextProvider(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateContextProviderBody.class,
                                "{\"config\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"name\":\"sample\",\"provider_type\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/context-providers"),
                mock.requests);
    }

    @Test
    void listOrgContextualRestrictions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"restrictions\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_selector\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"priority\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"user_requirement\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}]}");
        mock.client
                .security()
                .listOrgContextualRestrictions(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/contextual-restrictions"),
                mock.requests);
    }

    @Test
    void createOrgContextualRestriction() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_selector\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"enabled\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"priority\":-2147483648,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"user_requirement\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}");
        mock.client
                .security()
                .createOrgContextualRestriction(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateContextualRestrictionBody.class,
                                "{\"data_selector\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"name\":\"sample\",\"user_requirement\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}"));
        assertEquals(
                List.of(
                        "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/contextual-restrictions"),
                mock.requests);
    }

    @Test
    void retrieveEffective() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"column_label_matching\":false,\"contextual_restrictions_enabled\":true,\"office_hours_enabled\":false,\"read_only_mode\":true,\"rls_enabled_catalogs\":[\"sample\"],\"rls_enabled_schemas\":[\"sample\"],\"rls_enabled_tables\":[\"sample\"],\"rls_label_column\":\"sample\",\"sensitivity_enforcement\":false,\"table_label_matching\":true,\"zero_trust_mode\":false}");
        mock.client
                .security()
                .retrieveEffective(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/effective"),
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
                .updateOrgSecuritySettingsHandler(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateOrgSecuritySettingsBody.class, "{}"));
        assertEquals(
                List.of("PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"),
                mock.requests);
    }

    @Test
    void retrieveOrgUserContext() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"attribute_sources\":{\"alpha\":\"sample\"},\"attributes\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"user_id\":\"sample\"}");
        mock.client
                .security()
                .retrieveOrgUserContext(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "user_id");
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/user_id/context"),
                mock.requests);
    }
}
