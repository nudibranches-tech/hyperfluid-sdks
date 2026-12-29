// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class WorkloadSecurityVulnerabilitiesTest {

    @Test
    void exportHarborVulnerabilities() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"environments\":[\"sample\"],\"exported_at\":\"2024-03-15T10:30:45.123+02:00\",\"format\":\"sample\",\"incomplete\":[{\"image\":\"sample\",\"kind\":\"ManagedPostgreSQL\",\"namespace\":\"sample\",\"workload\":\"sample\",\"reasons\":[\"outdated\"]}],\"not_found\":[{\"kind\":\"ForgejoRunner\",\"name\":\"sample\",\"namespace\":\"sample\"}],\"not_scanned\":[{\"image\":\"sample\",\"kind\":\"Other\",\"namespace\":\"sample\",\"workload\":\"sample\",\"reason\":\"image_not_pulled\"}],\"organization\":\"sample\",\"version\":123456789,\"vulnerabilities\":[{\"affected\":[{\"image\":\"sample\",\"kind\":\"Kafka\",\"namespace\":\"sample\",\"workload\":\"sample\",\"targets\":[\"sample\"]}],\"cwe_ids\":[\"sample\"],\"id\":\"sample\",\"installed_version\":\"sample\",\"kev\":true,\"key\":\"sample\",\"pkg_name\":\"sample\",\"severity\":\"sample\"}]}");
        mock.client
                .workloadSecurity()
                .vulnerabilities()
                .exportHarborVulnerabilities(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export"),
                mock.requests);
    }

    @Test
    void exportSelectedVulnerabilities() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"environments\":[\"sample\"],\"exported_at\":\"2024-03-15T10:30:45.123+02:00\",\"format\":\"sample\",\"incomplete\":[{\"image\":\"sample\",\"kind\":\"ManagedPostgreSQL\",\"namespace\":\"sample\",\"workload\":\"sample\",\"reasons\":[\"outdated\"]}],\"not_found\":[{\"kind\":\"ForgejoRunner\",\"name\":\"sample\",\"namespace\":\"sample\"}],\"not_scanned\":[{\"image\":\"sample\",\"kind\":\"Other\",\"namespace\":\"sample\",\"workload\":\"sample\",\"reason\":\"image_not_pulled\"}],\"organization\":\"sample\",\"version\":123456789,\"vulnerabilities\":[{\"affected\":[{\"image\":\"sample\",\"kind\":\"Kafka\",\"namespace\":\"sample\",\"workload\":\"sample\",\"targets\":[\"sample\"]}],\"cwe_ids\":[\"sample\"],\"id\":\"sample\",\"installed_version\":\"sample\",\"kev\":true,\"key\":\"sample\",\"pkg_name\":\"sample\",\"severity\":\"sample\"}]}");
        mock.client
                .workloadSecurity()
                .vulnerabilities()
                .exportSelectedVulnerabilities(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.VulnerabilityExportRequest.class,
                                "{\"workloads\":[{\"kind\":\"AppInstance\",\"name\":\"sample\",\"namespace\":\"sample\"}]}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export"),
                mock.requests);
    }

    @Test
    void exportOrgVulnerabilities() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"environments\":[\"sample\"],\"exported_at\":\"2024-03-15T10:30:45.123+02:00\",\"format\":\"sample\",\"incomplete\":[{\"image\":\"sample\",\"kind\":\"ManagedPostgreSQL\",\"namespace\":\"sample\",\"workload\":\"sample\",\"reasons\":[\"outdated\"]}],\"not_found\":[{\"kind\":\"ForgejoRunner\",\"name\":\"sample\",\"namespace\":\"sample\"}],\"not_scanned\":[{\"image\":\"sample\",\"kind\":\"Other\",\"namespace\":\"sample\",\"workload\":\"sample\",\"reason\":\"image_not_pulled\"}],\"organization\":\"sample\",\"version\":123456789,\"vulnerabilities\":[{\"affected\":[{\"image\":\"sample\",\"kind\":\"Kafka\",\"namespace\":\"sample\",\"workload\":\"sample\",\"targets\":[\"sample\"]}],\"cwe_ids\":[\"sample\"],\"id\":\"sample\",\"installed_version\":\"sample\",\"kev\":true,\"key\":\"sample\",\"pkg_name\":\"sample\",\"severity\":\"sample\"}]}");
        mock.client
                .workloadSecurity()
                .vulnerabilities()
                .exportOrgVulnerabilities(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export"),
                mock.requests);
    }
}
