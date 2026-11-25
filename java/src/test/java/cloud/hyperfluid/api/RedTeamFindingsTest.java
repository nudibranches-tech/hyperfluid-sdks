// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class RedTeamFindingsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"absent_from_last_complete_run\":false,\"fingerprint\":\"sample\",\"first_seen_run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_seen_run_id\":\"00000000-0000-0000-0000-000000000000\",\"last_verdict\":\"rejected\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"title\":\"sample\"}]");
        mock.client
                .redTeam()
                .findings()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"identity\":{\"absent_from_last_complete_run\":false,\"fingerprint\":\"sample\",\"first_seen_run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_seen_run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"last_verdict\":\"rejected\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"title\":\"sample\"},\"occurrences\":[{\"fingerprint\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"record\":{\"verdict\":\"confirmed\",\"conditions\":[{\"description\":\"sample\",\"kind\":\"user_interaction\"}],\"confidence\":{\"reason\":\"sample\",\"score\":\"medium\"},\"description\":\"sample\",\"evidence\":[{\"description\":\"sample\",\"file\":\"sample\",\"line\":-9007199254740993}],\"execution\":{\"attacker_perspective\":\"sample\",\"instructions\":[\"sample\"],\"observed_result\":\"sample\",\"payloads\":[\"sample\"]},\"fingerprint\":\"sample\",\"intended_behavior\":\"sample\",\"remediation\":{\"strategy\":\"sample\"},\"root_cause\":\"sample\",\"severity\":{\"impact\":{\"reason\":\"sample\",\"score\":\"informational\"},\"likelihood\":{\"reason\":\"sample\",\"score\":\"critical\"},\"overall_severity\":\"medium\"},\"title\":\"sample\",\"trace\":[{\"description\":\"sample\",\"file\":\"sample\",\"kind\":\"sink\",\"line\":-9007199254740993,\"scope\":\"sample\"}]},\"run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"title\":\"sample\",\"verdict\":\"needs_validation\"}]}");
        mock.client
                .redTeam()
                .findings()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listEvents() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"actor_kind\":\"system\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"identity_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"verdict_change\",\"to_state\":\"fixed\"}]");
        mock.client
                .redTeam()
                .findings()
                .listEvents(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/events"),
                mock.requests);
    }

    @Test
    void updateOwnerValidation() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"absent_from_last_complete_run\":false,\"fingerprint\":\"sample\",\"first_seen_run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_seen_run_id\":\"00000000-0000-0000-0000-000000000000\",\"last_verdict\":\"rejected\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"title\":\"sample\"}");
        mock.client
                .redTeam()
                .findings()
                .updateOwnerValidation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.RedTeamOwnerValidationRequest.class,
                                "{\"validated\":true}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/owner-validation"),
                mock.requests);
    }

    @Test
    void retest() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"deadline_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"key_revoked\":false,\"lineage\":\"ad_hoc\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"prior_context\":\"full\",\"profile\":\"quick\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"requested_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"requested_by_kind\":\"user\",\"scope_paths\":[\"sample\"],\"status\":\"incomplete\",\"trigger\":\"manual\"}");
        mock.client
                .redTeam()
                .findings()
                .retest(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/retest"),
                mock.requests);
    }

    @Test
    void updateTriage() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"absent_from_last_complete_run\":false,\"fingerprint\":\"sample\",\"first_seen_run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"last_seen_run_id\":\"00000000-0000-0000-0000-000000000000\",\"last_verdict\":\"rejected\",\"repository_id\":\"00000000-0000-0000-0000-000000000000\",\"title\":\"sample\"}");
        mock.client
                .redTeam()
                .findings()
                .updateTriage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.RedTeamTriageRequest.class,
                                "{\"state\":\"false_positive\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/triage"),
                mock.requests);
    }
}
