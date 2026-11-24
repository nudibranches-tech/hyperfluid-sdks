// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class RedTeamRunsFindingsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"fingerprint\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"record\":{\"verdict\":\"confirmed\",\"conditions\":[{\"description\":\"sample\",\"kind\":\"system_configuration\"}],\"confidence\":{\"reason\":\"sample\",\"score\":\"medium\"},\"description\":\"sample\",\"evidence\":[{\"description\":\"sample\",\"file\":\"sample\",\"line\":-9007199254740993}],\"execution\":{\"attacker_perspective\":\"sample\",\"instructions\":[\"sample\"],\"observed_result\":\"sample\",\"payloads\":[\"sample\"]},\"fingerprint\":\"sample\",\"intended_behavior\":\"sample\",\"remediation\":{\"strategy\":\"sample\"},\"root_cause\":\"sample\",\"severity\":{\"impact\":{\"reason\":\"sample\",\"score\":\"critical\"},\"likelihood\":{\"reason\":\"sample\",\"score\":\"informational\"},\"overall_severity\":\"medium\"},\"title\":\"sample\",\"trace\":[{\"description\":\"sample\",\"file\":\"sample\",\"kind\":\"entrypoint\",\"line\":9007199254740993,\"scope\":\"sample\"}]},\"run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"title\":\"sample\",\"verdict\":\"rejected\"}]");
        mock.client
                .redTeam()
                .runs()
                .findings()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/findings"),
                mock.requests);
    }
}
