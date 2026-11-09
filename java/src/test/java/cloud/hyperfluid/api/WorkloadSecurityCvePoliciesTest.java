// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class WorkloadSecurityCvePoliciesTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"organization_rules\":[{\"actions\":[\"cut_ingress\"],\"alert_level\":\"critical\",\"conditions\":{},\"enabled\":false,\"grace_minutes\":123456789,\"id\":\"sample\",\"mode\":\"enforce\",\"name\":\"sample\",\"origin\":\"preset\"}],\"platform\":{\"enforcement_enabled\":false,\"internal_registry_requires_scan\":false,\"max_enforcements_per_hour\":-123456789,\"preset\":\"observer\"},\"platform_rules\":[{\"actions\":[\"cut_egress\"],\"alert_level\":\"critical\",\"conditions\":{},\"enabled\":true,\"grace_minutes\":-2147483648,\"id\":\"sample\",\"mode\":\"warn\",\"name\":\"sample\",\"origin\":\"preset\"}]}");
        mock.client
                .workloadSecurity()
                .cvePolicies()
                .retrieve(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/cve-policies"),
                mock.requests);
    }

    @Test
    void listEnforcements() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"actions\":[\"block_deploy\"],\"alert_level\":\"warning\",\"attribution\":\"sample\",\"first_seen_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"last_evaluated_at\":\"2023-12-31T23:59:59.999-05:30\",\"matched\":{\"match_count\":-123456789,\"sample\":[{\"classes\":[\"known_exploited\"],\"id\":\"sample\",\"severity\":\"unknown\"}]},\"mode\":\"warn\",\"namespace\":\"sample\",\"rule_id\":\"sample\",\"rule_name\":\"sample\",\"status\":\"dry_run\",\"summary\":\"sample\",\"workload_kind\":\"sample\",\"workload_name\":\"sample\"}]");
        mock.client
                .workloadSecurity()
                .cvePolicies()
                .listEnforcements(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/cve-policies/enforcements"),
                mock.requests);
    }
}
