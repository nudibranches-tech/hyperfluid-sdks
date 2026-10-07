// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class IcebergHealthTests
{
    [Fact]
    public async Task CheckHealth()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"summary\":{\"delete_files_total\":-9007199254740993,\"reclaimable_files\":-9007199254740993,\"small_files_total\":9007199254740993,\"tables_critical\":9007199254740993,\"tables_healthy\":-9007199254740993,\"tables_measured\":-9007199254740993,\"tables_needing_attention_out_of_scope\":-9007199254740993,\"tables_unknown\":-9007199254740993,\"tables_warning\":-9007199254740993},\"tables\":[{\"findings\":[{\"kind\":\"delete_debt\",\"observed\":12345.6789012345,\"remedy\":\"sample\",\"severity\":\"unknown\",\"threshold\":12345.6789012345}],\"in_maintenance_scope\":true,\"measured_at\":\"2024-03-15T10:30:45.123+02:00\",\"measured_by\":\"sample\",\"partial_measurement\":true,\"schema_name\":\"sample\",\"severity\":\"unknown\",\"short_name\":\"sample\",\"table_name\":\"sample\"}],\"thresholds\":{\"from_schedule\":true,\"small_file_threshold_bytes\":-9007199254740993,\"snapshot_retention_days\":-0.000123456789}}"
        );
        await mock.Client.IcebergHealth.CheckHealthAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health" },
            mock.Requests
        );
    }

    [Fact]
    public async Task HealthScanDataContainer()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"scan\":{\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"tables_failed\":2147483647,\"tables_scanned\":-123456789}}"
        );
        await mock.Client.IcebergHealth.HealthScanDataContainerAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "POST /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveDataContainerHealthScanLatest()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data_container_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"tables_failed\":-123456789,\"tables_scanned\":123456789}"
        );
        await mock.Client.IcebergHealth.RetrieveDataContainerHealthScanLatestAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan/latest" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveDataContainerHealthTable()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"findings\":[{\"kind\":\"history_bloat\",\"observed\":12345.6789012345,\"remedy\":\"sample\",\"severity\":\"critical\",\"threshold\":0.1}],\"in_maintenance_scope\":false,\"measured_at\":\"2024-03-15T10:30:45.123+02:00\",\"measured_by\":\"sample\",\"partial_measurement\":false,\"schema_name\":\"sample\",\"severity\":\"unknown\",\"short_name\":\"sample\",\"table_name\":\"sample\"}"
        );
        await mock.Client.IcebergHealth.RetrieveDataContainerHealthTableAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "schema_name",
            "table_name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/tables/schema_name/table_name",
            },
            mock.Requests
        );
    }
}
