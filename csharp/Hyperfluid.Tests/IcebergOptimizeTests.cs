// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class IcebergOptimizeTests
{
    [Fact]
    public async Task RetrieveDataContainerOptimize()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"analyze_statistics_enabled\":false,\"compact_files_enabled\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"exclude_patterns\":[\"sample\"],\"expire_snapshots_enabled\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"include_patterns\":[\"sample\"],\"max_parallel_tables\":-2147483648,\"remove_orphan_files_enabled\":false,\"schedule\":\"sample\",\"skip_unchanged\":false,\"suspend\":true,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.IcebergOptimize.RetrieveDataContainerOptimizeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateDataContainerOptimize()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"analyze_statistics_enabled\":false,\"compact_files_enabled\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"exclude_patterns\":[\"sample\"],\"expire_snapshots_enabled\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"include_patterns\":[\"sample\"],\"max_parallel_tables\":-2147483648,\"remove_orphan_files_enabled\":false,\"schedule\":\"sample\",\"skip_unchanged\":false,\"suspend\":true,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.IcebergOptimize.UpdateDataContainerOptimizeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpsertOptimizeConfigRequest>("{}")
        );
        Assert.Equal(
            new[] { "PUT /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteDataContainerOptimize()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.IcebergOptimize.DeleteDataContainerOptimizeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "DELETE /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDataContainerOptimizeHistory()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"optimize_config_id\":\"00000000-0000-0000-0000-000000000000\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"trigger_source\":\"sample\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
        );
        await mock.Client.IcebergOptimize.ListDataContainerOptimizeHistoryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/history" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveDataContainerOptimizeSummary()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bytes_reclaimed\":9007199254740993,\"files_removed\":-9007199254740993,\"runs_failed\":-9007199254740993,\"runs_running\":9007199254740993,\"runs_succeeded\":-9007199254740993,\"runs_total\":9007199254740993,\"snapshots_expired\":-9007199254740993,\"window_days\":-2147483648}"
        );
        await mock.Client.IcebergOptimize.RetrieveDataContainerOptimizeSummaryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/summary" },
            mock.Requests
        );
    }

    [Fact]
    public async Task OptimizeTriggerDataContainer()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"optimize_config_id\":\"00000000-0000-0000-0000-000000000000\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"trigger_source\":\"sample\"}"
        );
        await mock.Client.IcebergOptimize.OptimizeTriggerDataContainerAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "POST /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/trigger" },
            mock.Requests
        );
    }
}
