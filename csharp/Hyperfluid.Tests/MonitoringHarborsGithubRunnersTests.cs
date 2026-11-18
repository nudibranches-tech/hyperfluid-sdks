// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class MonitoringHarborsGithubRunnersTests
{
    [Fact]
    public async Task ListEgressFlows()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"flows\":[{\"count\":-9007199254740993,\"destination\":\"sample\",\"kind\":\"identity\",\"last_seen\":\"2024-03-15T10:30:45.123+02:00\",\"verdict\":\"forwarded\"}],\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"window_secs\":9007199254740993}"
        );
        await mock.Client.Monitoring.Harbors.GithubRunners.ListEgressFlowsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name/egress-flows",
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
        await mock.Client.Monitoring.Harbors.GithubRunners.ListLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.Harbors.GithubRunners.ListMetricsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name/metrics",
            },
            mock.Requests
        );
    }
}
