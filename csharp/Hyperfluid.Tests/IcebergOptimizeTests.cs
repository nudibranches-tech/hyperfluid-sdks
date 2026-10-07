// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class IcebergOptimizeTests
{
    [Fact]
    public async Task CreateRun()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"previous_snapshots\":{\"alpha\":\"sample\"},\"run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"
        );
        await mock.Client.IcebergOptimize.CreateRunAsync(
            "optimize_name",
            PerseidMock.Decode<global::Hyperfluid.Models.RegisterOptimizeRunRequest>("{}")
        );
        Assert.Equal(new[] { "POST /api/internal/iceberg-optimize/optimize_name/runs" }, mock.Requests);
    }

    [Fact]
    public async Task UpdateRunStatus()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"updated\":false}");
        await mock.Client.IcebergOptimize.UpdateRunStatusAsync(
            "optimize_name",
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateOptimizeRunStatusRequest>("{\"status\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/internal/iceberg-optimize/optimize_name/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/status",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateStatus()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"updated\":false}");
        await mock.Client.IcebergOptimize.UpdateStatusAsync(
            "optimize_name",
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateOptimizeRunStatusRequest>("{\"status\":\"sample\"}")
        );
        Assert.Equal(new[] { "PATCH /api/internal/iceberg-optimize/optimize_name/status" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveDataContainerOptimize()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"analyze_statistics_enabled\":false,\"compact_files_enabled\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"exclude_patterns\":[\"sample\"],\"expire_snapshots_enabled\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"include_patterns\":[\"sample\"],\"max_parallel_tables\":-2147483648,\"remove_orphan_files_enabled\":false,\"schedule\":\"sample\",\"skip_unchanged\":true,\"suspend\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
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
            "{\"analyze_statistics_enabled\":false,\"compact_files_enabled\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"exclude_patterns\":[\"sample\"],\"expire_snapshots_enabled\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"include_patterns\":[\"sample\"],\"max_parallel_tables\":-2147483648,\"remove_orphan_files_enabled\":false,\"schedule\":\"sample\",\"skip_unchanged\":true,\"suspend\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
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
            "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"optimize_config_id\":\"00000000-0000-0000-0000-000000000000\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"trigger_source\":\"sample\"}]"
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
    public async Task RetrieveDataContainerOptimizeRun()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"optimize_config_id\":\"00000000-0000-0000-0000-000000000000\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"trigger_source\":\"sample\"}"
        );
        await mock.Client.IcebergOptimize.RetrieveDataContainerOptimizeRunAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDataContainerOptimizeRunLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}"
        );
        await mock.Client.IcebergOptimize.ListDataContainerOptimizeRunLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
            },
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
