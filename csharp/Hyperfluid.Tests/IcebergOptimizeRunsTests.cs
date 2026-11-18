// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class IcebergOptimizeRunsTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"optimize_config_id\":\"00000000-0000-0000-0000-000000000000\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"trigger_source\":\"sample\"}"
        );
        await mock.Client.IcebergOptimize.Runs.RetrieveAsync(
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
    public async Task ListLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"30m\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":-9007199254740993}],\"start\":9007199254740993,\"truncated\":false}"
        );
        await mock.Client.IcebergOptimize.Runs.ListLogsAsync(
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
}
