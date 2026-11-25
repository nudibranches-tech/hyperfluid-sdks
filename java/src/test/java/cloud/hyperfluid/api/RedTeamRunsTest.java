// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class RedTeamRunsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_revoked\":false,\"lineage\":\"ad_hoc\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"prior_context\":\"full\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"requested_by_kind\":\"user\",\"scope_paths\":[\"sample\"],\"status\":\"incomplete\",\"trigger\":\"manual\"}]");
        mock.client
                .redTeam()
                .runs()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_revoked\":false,\"lineage\":\"ad_hoc\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"prior_context\":\"full\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"requested_by_kind\":\"user\",\"scope_paths\":[\"sample\"],\"status\":\"incomplete\",\"trigger\":\"manual\"}");
        mock.client
                .redTeam()
                .runs()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.StartRedTeamRunRequest.class,
                                "{\"profile\":\"standard\",\"repository_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_revoked\":false,\"lineage\":\"ad_hoc\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"prior_context\":\"full\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"requested_by_kind\":\"user\",\"scope_paths\":[\"sample\"],\"status\":\"incomplete\",\"trigger\":\"manual\"}");
        mock.client
                .redTeam()
                .runs()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void cancel() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_revoked\":false,\"lineage\":\"ad_hoc\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"prior_context\":\"full\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"requested_by_kind\":\"user\",\"scope_paths\":[\"sample\"],\"status\":\"incomplete\",\"trigger\":\"manual\"}");
        mock.client
                .redTeam()
                .runs()
                .cancel(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel"),
                mock.requests);
    }

    @Test
    void retrieveDocument() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"body\":\"sample\",\"bytes\":123456789,\"kind\":\"needs_validation\",\"run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"sha256\":\"sample\"}");
        mock.client
                .redTeam()
                .runs()
                .retrieveDocument(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "kind");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/documents/kind"),
                mock.requests);
    }

    @Test
    void exportFindings() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"findings\":[{\"fingerprint\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"record\":{\"verdict\":\"confirmed\",\"conditions\":[{\"description\":\"sample\",\"kind\":\"third_party_dependency\"}],\"confidence\":{\"reason\":\"sample\",\"score\":\"high\"},\"description\":\"sample\",\"evidence\":[{\"description\":\"sample\",\"file\":\"sample\",\"line\":9007199254740993}],\"execution\":{\"attacker_perspective\":\"sample\",\"instructions\":[\"sample\"],\"observed_result\":\"sample\",\"payloads\":[\"sample\"]},\"fingerprint\":\"sample\",\"intended_behavior\":\"sample\",\"remediation\":{\"strategy\":\"sample\"},\"root_cause\":\"sample\",\"severity\":{\"impact\":{\"reason\":\"sample\",\"score\":\"medium\"},\"likelihood\":{\"reason\":\"sample\",\"score\":\"critical\"},\"overall_severity\":\"informational\"},\"title\":\"sample\",\"trace\":[{\"description\":\"sample\",\"file\":\"sample\",\"kind\":\"entrypoint\",\"line\":-9007199254740993,\"scope\":\"sample\"}]},\"run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"title\":\"sample\",\"verdict\":\"rejected\"}],\"format\":\"sample\",\"method\":\"sample\",\"run\":{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"git_ref\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"lineage\":\"tracked\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"repository_url\":\"sample\",\"status\":\"pending\"},\"version\":-2147483648}");
        mock.client
                .redTeam()
                .runs()
                .exportFindings(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/export/findings"),
                mock.requests);
    }

    @Test
    void exportSarif() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}");
        mock.client
                .redTeam()
                .runs()
                .exportSarif(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/export/sarif"),
                mock.requests);
    }

    @Test
    void listValidationErrors() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"errors\":[{\"pointer\":\"sample\",\"rule\":\"invalid_enum\"}],\"run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"total\":-2147483648}");
        mock.client
                .redTeam()
                .runs()
                .listValidationErrors(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/validation-errors"),
                mock.requests);
    }
}
