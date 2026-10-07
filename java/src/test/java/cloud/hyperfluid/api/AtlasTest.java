// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AtlasTest {

    @Test
    void retrieveOrganizationDocArticle() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"capability_ids\":[\"sample\"],\"id\":\"sample\",\"kind\":\"sample\",\"locale\":\"sample\",\"path\":\"sample\",\"personas\":[\"sample\"],\"reading_minutes\":-123456789,\"related\":[\"sample\"],\"services\":[\"sample\"],\"source_paths\":[\"sample\"],\"summary\":\"sample\",\"title\":\"sample\",\"verification\":{\"reviewed_at\":\"sample\",\"runtime_verified\":true,\"status\":\"sample\"},\"markdown\":\"sample\"}");
        mock.client
                .atlas()
                .retrieveOrganizationDocArticle(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "doc_id");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/articles/doc_id"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationDocAsset() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        mock.client
                .atlas()
                .retrieveOrganizationDocAsset(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "asset_id");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/assets/asset_id"),
                mock.requests);
    }

    @Test
    void docsAssistantOrganization() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"answer\":\"sample\",\"sources\":[{\"document_id\":\"sample\",\"excerpt\":\"sample\",\"section_id\":\"sample\",\"title\":\"sample\"}],\"status\":\"no_sources\"}");
        mock.client
                .atlas()
                .docsAssistantOrganization(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AtlasAssistantRequest.class,
                                "{\"question\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/assistant"),
                mock.requests);
    }

    @Test
    void updateOrganizationDocEntry() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"expected_revision\":9007199254740993,\"kind\":\"progress\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"owner_id\":\"00000000-0000-0000-0000-000000000000\",\"revision\":9007199254740993,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .atlas()
                .updateOrganizationDocEntry(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AtlasSaveEntry.class,
                                "{\"expected_revision\":9007199254740993,\"kind\":\"progress\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listOrganizationDocEntryHistory() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"content\":{\"expected_revision\":9007199254740993,\"kind\":\"collection\"},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"revision\":9007199254740993}]");
        mock.client
                .atlas()
                .listOrganizationDocEntryHistory(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6/history"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationDocsManifest() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"articles\":[{\"capability_ids\":[\"sample\"],\"id\":\"sample\",\"kind\":\"sample\",\"locale\":\"sample\",\"path\":\"sample\",\"personas\":[\"sample\"],\"reading_minutes\":-123456789,\"related\":[\"sample\"],\"services\":[\"sample\"],\"source_paths\":[\"sample\"],\"summary\":\"sample\",\"title\":\"sample\",\"verification\":{\"reviewed_at\":\"sample\",\"runtime_verified\":true,\"status\":\"sample\"}}],\"personas\":[{\"id\":\"sample\",\"label\":{\"en\":\"sample\",\"fr\":\"sample\"},\"summary\":{\"en\":\"sample\",\"fr\":\"sample\"}}],\"schema_version\":-2147483648,\"version\":\"sample\"}");
        mock.client
                .atlas()
                .retrieveOrganizationDocsManifest(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/manifest"),
                mock.requests);
    }

    @Test
    void listOrganizationDocs() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"caller_id\":\"00000000-0000-0000-0000-000000000000\",\"can_publish\":true,\"entries\":[{\"expected_revision\":9007199254740993,\"kind\":\"note\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"owner_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"revision\":-9007199254740993,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]}");
        mock.client
                .atlas()
                .listOrganizationDocs(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/me"),
                mock.requests);
    }

    @Test
    void docsSearchOrganization() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"organization_content_available\":false,\"query\":\"sample\",\"results\":[{\"doc_id\":\"sample\",\"excerpt\":\"sample\",\"kind\":\"sample\",\"locale\":\"sample\",\"score\":2147483647,\"section_id\":\"sample\",\"summary\":\"sample\",\"title\":\"sample\"}],\"total\":9007199254740993}");
        mock.client
                .atlas()
                .docsSearchOrganization(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AtlasSearchRequest.class,
                                "{\"query\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/search"),
                mock.requests);
    }
}
