// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class WorkloadSecurityVulnerabilitiesTests
{
    [Fact]
    public async Task ExportHarborVulnerabilities()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"environments\":[\"sample\"],\"exported_at\":\"2024-03-15T10:30:45.123+02:00\",\"format\":\"sample\",\"incomplete\":[{\"image\":\"sample\",\"kind\":\"Trino\",\"namespace\":\"sample\",\"workload\":\"sample\",\"reasons\":[\"outdated\"]}],\"not_found\":[{\"kind\":\"ForgejoRunner\",\"name\":\"sample\",\"namespace\":\"sample\"}],\"not_scanned\":[{\"image\":\"sample\",\"kind\":\"ComputeDock\",\"namespace\":\"sample\",\"workload\":\"sample\",\"reason\":\"scan_pending\"}],\"organization\":\"sample\",\"version\":123456789,\"vulnerabilities\":[{\"affected\":[{\"image\":\"sample\",\"kind\":\"Kafka\",\"namespace\":\"sample\",\"workload\":\"sample\",\"targets\":[\"sample\"]}],\"cwe_ids\":[\"sample\"],\"id\":\"sample\",\"installed_version\":\"sample\",\"kev\":true,\"key\":\"sample\",\"pkg_name\":\"sample\",\"severity\":\"sample\"}]}"
        );
        await mock.Client.WorkloadSecurity.Vulnerabilities.ExportHarborVulnerabilitiesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ExportSelectedVulnerabilities()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"environments\":[\"sample\"],\"exported_at\":\"2024-03-15T10:30:45.123+02:00\",\"format\":\"sample\",\"incomplete\":[{\"image\":\"sample\",\"kind\":\"Trino\",\"namespace\":\"sample\",\"workload\":\"sample\",\"reasons\":[\"outdated\"]}],\"not_found\":[{\"kind\":\"ForgejoRunner\",\"name\":\"sample\",\"namespace\":\"sample\"}],\"not_scanned\":[{\"image\":\"sample\",\"kind\":\"ComputeDock\",\"namespace\":\"sample\",\"workload\":\"sample\",\"reason\":\"scan_pending\"}],\"organization\":\"sample\",\"version\":123456789,\"vulnerabilities\":[{\"affected\":[{\"image\":\"sample\",\"kind\":\"Kafka\",\"namespace\":\"sample\",\"workload\":\"sample\",\"targets\":[\"sample\"]}],\"cwe_ids\":[\"sample\"],\"id\":\"sample\",\"installed_version\":\"sample\",\"kev\":true,\"key\":\"sample\",\"pkg_name\":\"sample\",\"severity\":\"sample\"}]}"
        );
        await mock.Client.WorkloadSecurity.Vulnerabilities.ExportSelectedVulnerabilitiesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.VulnerabilityExportRequest>(
                "{\"workloads\":[{\"kind\":\"AppInstance\",\"name\":\"sample\",\"namespace\":\"sample\"}]}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ExportOrgVulnerabilities()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"environments\":[\"sample\"],\"exported_at\":\"2024-03-15T10:30:45.123+02:00\",\"format\":\"sample\",\"incomplete\":[{\"image\":\"sample\",\"kind\":\"Trino\",\"namespace\":\"sample\",\"workload\":\"sample\",\"reasons\":[\"outdated\"]}],\"not_found\":[{\"kind\":\"ForgejoRunner\",\"name\":\"sample\",\"namespace\":\"sample\"}],\"not_scanned\":[{\"image\":\"sample\",\"kind\":\"ComputeDock\",\"namespace\":\"sample\",\"workload\":\"sample\",\"reason\":\"scan_pending\"}],\"organization\":\"sample\",\"version\":123456789,\"vulnerabilities\":[{\"affected\":[{\"image\":\"sample\",\"kind\":\"Kafka\",\"namespace\":\"sample\",\"workload\":\"sample\",\"targets\":[\"sample\"]}],\"cwe_ids\":[\"sample\"],\"id\":\"sample\",\"installed_version\":\"sample\",\"kev\":true,\"key\":\"sample\",\"pkg_name\":\"sample\",\"severity\":\"sample\"}]}"
        );
        await mock.Client.WorkloadSecurity.Vulnerabilities.ExportOrgVulnerabilitiesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/vulnerabilities/export",
            },
            mock.Requests
        );
    }
}
