// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class MonitoringTests
{
    [Fact]
    public async Task ListFlinkDeploymentLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"30m\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":-9007199254740993}],\"start\":9007199254740993,\"truncated\":false}"
        );
        await mock.Client.Monitoring.ListFlinkDeploymentLogsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListFlinkDeploymentMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ListFlinkDeploymentMetricsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListKafkaReplicationMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ListKafkaReplicationMetricsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListAiAgentMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ListAiAgentMetricsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListAirflowLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"30m\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":-9007199254740993}],\"start\":9007199254740993,\"truncated\":false}"
        );
        await mock.Client.Monitoring.ListAirflowLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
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
        await mock.Client.Monitoring.ListLogsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/logs" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListNextflowRunLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"30m\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":-9007199254740993}],\"start\":9007199254740993,\"truncated\":false}"
        );
        await mock.Client.Monitoring.ListNextflowRunLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOverview()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.RetrieveOverviewAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/overview" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListScheduledQueryMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ListScheduledQueryMetricsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/scheduled-queries/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
            },
            mock.Requests
        );
    }
}
