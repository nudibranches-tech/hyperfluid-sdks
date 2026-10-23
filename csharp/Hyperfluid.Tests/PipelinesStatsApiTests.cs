// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class PipelinesStatsApiTests
{
    [Fact]
    public async Task GetPipelinesStats()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"active\":-9007199254740993,\"by_type\":[{\"count\":-9007199254740993,\"type\":\"sample\"}],\"recent\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"org_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":false,\"suspended\":false,\"type\":\"sample\"}],\"suspended\":9007199254740993,\"total\":-9007199254740993}"
        );
        await mock.Client.Pipelines.Stats.GetPipelinesStatsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/stats" },
            mock.Requests
        );
    }

    [Fact]
    public async Task GetPipelineStats()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"completed_runs\":-9007199254740993,\"failed_runs\":9007199254740993,\"total_failures\":9007199254740993,\"total_runs\":-9007199254740993}"
        );
        await mock.Client.Pipelines.Stats.GetPipelineStatsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/stats",
            },
            mock.Requests
        );
    }
}
