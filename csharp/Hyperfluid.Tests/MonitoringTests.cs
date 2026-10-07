// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class MonitoringTests
{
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
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}"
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
    public async Task ListBifrostEvents()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"events\":[{\"ts\":\"sample\"}],\"range\":\"6h\",\"start\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ListBifrostEventsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/bifrost/events" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveBifrostOverview()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"distinct_principals\":-9007199254740993,\"distinct_tables\":9007199254740993,\"end\":-9007199254740993,\"error_rate\":-0.000123456789,\"range\":\"6h\",\"start\":-9007199254740993,\"total_queries\":-9007199254740993}"
        );
        await mock.Client.Monitoring.RetrieveBifrostOverviewAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/bifrost/overview" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListComputeDockLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}"
        );
        await mock.Client.Monitoring.ListComputeDockLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/compute-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListComputeDockMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ListComputeDockMetricsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/compute-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListContainerAppCustomMetricsNames()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"names\":[\"sample\"],\"range\":\"sample\",\"resource_id\":\"sample\"}"
        );
        await mock.Client.Monitoring.ListContainerAppCustomMetricsNamesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/custom-metrics/names",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CustomMetricsQueryContainerApp()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"range\":\"sample\",\"resource_id\":\"sample\",\"series\":[{\"label\":\"sample\",\"labels\":{\"alpha\":\"sample\"},\"points\":[{\"ts\":9007199254740993}]}],\"start\":-9007199254740993,\"step_seconds\":9007199254740993,\"truncated\":false}"
        );
        await mock.Client.Monitoring.CustomMetricsQueryContainerAppAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CustomMetricsQueryRequest>(
                "{\"query\":\"sample\",\"range\":\"6h\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/custom-metrics/query",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListContainerAppLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}"
        );
        await mock.Client.Monitoring.ListContainerAppLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListContainerAppMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ListContainerAppMetricsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListContainerAppVolumes()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"resource_id\":\"sample\",\"volumes\":[{\"claim_name\":\"sample\",\"mount_path\":\"sample\",\"name\":\"sample\",\"size\":\"sample\"}]}"
        );
        await mock.Client.Monitoring.ListContainerAppVolumesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDataDockLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}"
        );
        await mock.Client.Monitoring.ListDataDockLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDataDockMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ListDataDockMetricsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}"
        );
        await mock.Client.Monitoring.ListDevWorkstationLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ListDevWorkstationMetricsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveDevWorkstationSetupReport()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"outcome\":\"succeeded\",\"output_truncated\":false,\"script_output\":[\"sample\"]}"
        );
        await mock.Client.Monitoring.RetrieveDevWorkstationSetupReportAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/setup-report",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveHarborContainerAppsUsage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"apps\":[{\"app_id\":\"00000000-0000-0000-0000-000000000000\",\"cpu_allocation_millicores\":-2147483648,\"cpu_millicores\":[{\"ts\":-9007199254740993}],\"instances\":[{\"name\":\"sample\",\"restarts\":-9007199254740993}],\"memory_limit_mib\":-2147483648,\"memory_mib\":[{\"ts\":9007199254740993}],\"restarts\":9007199254740993}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"range\":\"sample\"}"
        );
        await mock.Client.Monitoring.RetrieveHarborContainerAppsUsageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/usage",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListHarborGithubRunnerEgressFlows()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"flows\":[{\"count\":-9007199254740993,\"destination\":\"sample\",\"kind\":\"identity\",\"last_seen\":\"2024-03-15T10:30:45.123+02:00\",\"verdict\":\"forwarded\"}],\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"window_secs\":9007199254740993}"
        );
        await mock.Client.Monitoring.ListHarborGithubRunnerEgressFlowsAsync(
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
    public async Task ListHarborGithubRunnerLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}"
        );
        await mock.Client.Monitoring.ListHarborGithubRunnerLogsAsync(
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
    public async Task ListHarborGithubRunnerMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ListHarborGithubRunnerMetricsAsync(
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

    [Fact]
    public async Task ListHfKeyValueCachLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}"
        );
        await mock.Client.Monitoring.ListHfKeyValueCachLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/hf-key-value-caches/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListHfKeyValueCachMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ListHfKeyValueCachMetricsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/hf-key-value-caches/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListKafkaServiceLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}"
        );
        await mock.Client.Monitoring.ListKafkaServiceLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListKafkaServiceMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ListKafkaServiceMetricsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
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
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}"
        );
        await mock.Client.Monitoring.ListLogsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/logs" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListManagedPostgresqlLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}"
        );
        await mock.Client.Monitoring.ListManagedPostgresqlLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListManagedPostgresqlMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ListManagedPostgresqlMetricsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListModelServingLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}"
        );
        await mock.Client.Monitoring.ListModelServingLogsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/model-servings/name/logs",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListModelServingMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ListModelServingMetricsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/model-servings/name/metrics",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListNextflowRunLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}"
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
}
