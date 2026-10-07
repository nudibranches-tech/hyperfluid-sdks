// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class TableClassificationsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"classifications\":[{\"ai_generated\":false,\"classified_at\":\"2024-03-15T10:30:45.123+02:00\",\"compliance_tags\":[\"sample\"],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"sensitivity\":\"restricted\",\"table_fqdn\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}");
        mock.client
                .tableClassifications()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"ai_generated\":true,\"classified_at\":\"2024-03-15T10:30:45.123+02:00\",\"compliance_tags\":[\"sample\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sensitivity\":\"internal\",\"table_fqdn\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .tableClassifications()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateTableClassificationBody.class,
                                "{\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sensitivity\":\"restricted\",\"table_fqdn\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications"),
                mock.requests);
    }

    @Test
    void aiClassify() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"classified_count\":-9007199254740993,\"failed_count\":9007199254740993,\"results\":[{\"compliance_tags\":[\"sample\"],\"confidence\":-2.25,\"reasoning\":\"sample\",\"sensitivity\":\"internal\",\"table_fqdn\":\"sample\"}]}");
        mock.client
                .tableClassifications()
                .aiClassify(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AiClassifyRequestBody.class,
                                "{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"table_fqdns\":[\"sample\"]}"));
        assertEquals(
                List.of(
                        "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/ai-classify"),
                mock.requests);
    }

    @Test
    void listStats() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"ai_classified_count\":-9007199254740993,\"classified_count\":9007199254740993,\"confidential_count\":-9007199254740993,\"financial_count\":9007199254740993,\"internal_count\":-9007199254740993,\"legal_count\":9007199254740993,\"manual_classified_count\":-9007199254740993,\"pci_count\":9007199254740993,\"phi_count\":-9007199254740993,\"pii_count\":9007199254740993,\"public_count\":-9007199254740993,\"restricted_count\":9007199254740993,\"total_tables\":-9007199254740993}");
        mock.client
                .tableClassifications()
                .listStats(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/stats"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .tableClassifications()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"ai_generated\":true,\"classified_at\":\"2024-03-15T10:30:45.123+02:00\",\"compliance_tags\":[\"sample\"],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sensitivity\":\"internal\",\"table_fqdn\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .tableClassifications()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateTableClassificationBody.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
