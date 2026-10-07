// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class PipelinesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"org_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":true,\"suspended\":true,\"type\":\"sample\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}");
        mock.client
                .pipelines()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines"),
                mock.requests);
    }

    @Test
    void getPipelinesStats() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"active\":-9007199254740993,\"by_type\":[{\"count\":-9007199254740993,\"type\":\"sample\"}],\"recent\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"org_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":false,\"suspended\":false,\"type\":\"sample\"}],\"suspended\":9007199254740993,\"total\":-9007199254740993}");
        mock.client
                .pipelines()
                .getPipelinesStats(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/stats"),
                mock.requests);
    }

    @Test
    void testImapConnection() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"message\":\"sample\",\"success\":true}");
        mock.client
                .pipelines()
                .testImapConnection(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.TestImapConnectionRequest.class,
                                "{\"folder\":\"sample\",\"host\":\"sample\",\"port\":2147483647,\"username\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/test-imap-connection"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"groups\":[{\"fields\":[{\"copyable\":false,\"label\":\"sample\",\"sensitive\":false,\"value\":\"sample\"}],\"title\":\"sample\"}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"schedule\":\"sample\",\"status\":true,\"suspended\":false,\"type\":\"sample\"}");
        mock.client
                .pipelines()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .pipelines()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .pipelines()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdatePipelineRequest.class,
                                "{\"suspend\":true}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateConfig() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .pipelines()
                .updateConfig(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdatePipelineConfigRequest.class,
                                "{\"type\":\"share_point\",\"bucket_name\":\"sample\",\"source\":{\"client_id\":\"sample\",\"site_url\":\"sample\",\"tenant_id\":\"sample\"}}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/config"),
                mock.requests);
    }

    @Test
    void refreshCredentials() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"pipeline_id\":\"00000000-0000-0000-0000-000000000000\",\"refreshed_at\":\"2024-03-15T10:30:45.123+02:00\",\"sources\":[\"sample\"]}");
        mock.client
                .pipelines()
                .refreshCredentials(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/refresh-credentials"),
                mock.requests);
    }

    @Test
    void countPipelineRefs() throws Exception {
        PerseidMock mock = new PerseidMock(200, "text/plain", "sample");
        mock.client
                .pipelines()
                .countPipelineRefs(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/refs"),
                mock.requests);
    }

    @Test
    void resume() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .pipelines()
                .resume(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/resume"),
                mock.requests);
    }

    @Test
    void listRuns() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"runs\":[{\"average_step_duration_millis\":-9007199254740993,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"failures\":9007199254740993,\"files_processed\":9007199254740993,\"files_scanned\":-9007199254740993,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"last_heartbeat_at\":\"2023-12-31T23:59:59.999-05:30\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"pipeline_id\":\"00000000-0000-0000-0000-000000000000\",\"run_duration_millis\":-9007199254740993,\"status\":\"failed\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}");
        mock.client
                .pipelines()
                .listRuns(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs"),
                mock.requests);
    }

    @Test
    void retrieveRun() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"run\":{\"average_step_duration_millis\":-9007199254740993,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"failures\":9007199254740993,\"files_processed\":9007199254740993,\"files_scanned\":-9007199254740993,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"last_heartbeat_at\":\"2023-12-31T23:59:59.999-05:30\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"pipeline_id\":\"00000000-0000-0000-0000-000000000000\",\"run_duration_millis\":-9007199254740993,\"status\":\"failed\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}}");
        mock.client
                .pipelines()
                .retrieveRun(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listRunLogs() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}");
        mock.client
                .pipelines()
                .listRunLogs(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"),
                mock.requests);
    }

    @Test
    void getPipelineStats() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"completed_runs\":-9007199254740993,\"failed_runs\":9007199254740993,\"total_failures\":9007199254740993,\"total_runs\":-9007199254740993}");
        mock.client
                .pipelines()
                .getPipelineStats(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/stats"),
                mock.requests);
    }

    @Test
    void suspend() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .pipelines()
                .suspend(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/suspend"),
                mock.requests);
    }

    @Test
    void trigger() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .pipelines()
                .trigger(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/trigger"),
                mock.requests);
    }

    @Test
    void listRefsList() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"attempts\":-9007199254740993,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"key\":\"sample\",\"pipeline_checksum\":\"sample\",\"pipeline_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"failed\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]");
        mock.client.pipelines().listRefsList();
        assertEquals(List.of("GET /api/v1/refs/list"), mock.requests);
    }

    @Test
    void updateRef() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"attempts\":-9007199254740993,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"key\":\"sample\",\"pipeline_checksum\":\"sample\",\"pipeline_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"failed\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .pipelines()
                .updateRef(
                        "key",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateRefRequest.class,
                                "{\"attempts\":-9007199254740993,\"key\":\"sample\",\"pipeline_checksum\":\"sample\",\"pipeline_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":\"skipped\"}"));
        assertEquals(List.of("PUT /api/v1/refs/key"), mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"org_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":true,\"suspended\":false,\"type\":\"sample\"}");
        mock.client
                .pipelines()
                .create(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreatePipelineRequestV2.class,
                                "{\"type\":\"file_sorter\",\"classification\":{\"labels\":[{\"type\":\"static\",\"description\":\"sample\",\"id\":\"sample\"}],\"model_name\":\"sample\"},\"destination\":{},\"metadata_storage\":{\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"schema_name\":\"sample\",\"table_name\":\"sample\"},\"pipeline\":{\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_slug\":\"sample\"},\"routing\":{},\"source\":{\"type\":\"data_container\",\"data_container_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}}"));
        assertEquals(List.of("POST /api/v2/pipelines"), mock.requests);
    }
}
