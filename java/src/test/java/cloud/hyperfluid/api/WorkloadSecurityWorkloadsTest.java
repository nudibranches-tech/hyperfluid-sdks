// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class WorkloadSecurityWorkloadsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"containers\":-9007199254740993,\"counts\":{\"critical\":-123456789,\"high\":-123456789,\"low\":-123456789,\"medium\":123456789,\"unknown\":2147483647},\"egress_policy\":false,\"exposed\":true,\"exposure_hosts\":[\"sample\"],\"fixable\":{\"critical\":-123456789,\"high\":123456789,\"total\":2147483647},\"images\":[{\"digest\":\"sample\",\"image_ref\":\"sample\"}],\"ingress_policy\":true,\"internal\":false,\"kind\":\"HfKeyValueCache\",\"name\":\"sample\",\"namespace\":\"sample\",\"restart_count\":-123456789,\"risk_tier\":2147483647,\"scan_state\":\"never_scanned\"}]");
        mock.client
                .workloadSecurity()
                .workloads()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/workloads"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"containers\":[{\"container\":\"sample\",\"image_ref\":\"sample\",\"init_container\":true,\"internal\":false,\"pod\":\"sample\",\"pod_phase\":\"sample\",\"ready\":false,\"restart_count\":-2147483648}],\"images\":[{\"counts\":{\"critical\":2147483647,\"high\":-123456789,\"low\":-123456789,\"medium\":-123456789,\"unknown\":2147483647},\"digest\":\"sample\",\"findings_truncated\":true,\"fixable\":{\"critical\":123456789,\"high\":-123456789,\"total\":2147483647},\"image_ref\":\"sample\",\"running_in\":[{\"kind\":\"Agent\",\"name\":\"sample\",\"namespace\":\"sample\"}],\"scan_state\":\"never_scanned\",\"status\":\"succeeded\",\"trigger\":\"first_sight\"}],\"network\":{\"egress_policy\":true,\"exposed\":false,\"exposure_hosts\":[\"sample\"],\"ingress_policy\":false,\"links_in\":[{\"name\":\"sample\",\"peer_kind\":\"ForgejoRunner\",\"peer_name\":\"sample\",\"ports\":[{\"port\":-123456789,\"protocol\":\"sample\"}],\"ready\":false}],\"links_out\":[{\"name\":\"sample\",\"peer_kind\":\"Other\",\"peer_name\":\"sample\",\"ports\":[{\"port\":2147483647,\"protocol\":\"sample\"}],\"ready\":true}]},\"observed\":{\"available\":false,\"flows\":[{\"count\":-9007199254740993,\"declared\":true,\"direction\":\"egress\",\"peer_namespace\":\"sample\",\"peer_workload\":\"sample\",\"verdict\":\"dropped\"}],\"window\":\"sample\"},\"workload\":{\"containers\":9007199254740993,\"counts\":{\"critical\":-123456789,\"high\":-2147483648,\"low\":-123456789,\"medium\":2147483647,\"unknown\":-123456789},\"egress_policy\":false,\"exposed\":true,\"exposure_hosts\":[\"sample\"],\"fixable\":{\"critical\":123456789,\"high\":-2147483648,\"total\":-123456789},\"images\":[{\"digest\":\"sample\",\"image_ref\":\"sample\"}],\"ingress_policy\":true,\"internal\":false,\"kind\":\"ManagedPostgreSQL\",\"name\":\"sample\",\"namespace\":\"sample\",\"restart_count\":2147483647,\"risk_tier\":-2147483648,\"scan_state\":\"scanning\"}}");
        mock.client
                .workloadSecurity()
                .workloads()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "namespace",
                        cloud.hyperfluid.models.WorkloadKind.of("ContainerApp"),
                        "name");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/workloads/namespace/ContainerApp/name"),
                mock.requests);
    }
}
