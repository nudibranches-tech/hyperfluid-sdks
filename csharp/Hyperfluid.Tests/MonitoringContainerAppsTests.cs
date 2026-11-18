// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class MonitoringContainerAppsTests
{
    [Fact]
    public async Task ListLogs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"30m\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":-9007199254740993}],\"start\":9007199254740993,\"truncated\":false}"
        );
        await mock.Client.Monitoring.ContainerApps.ListLogsAsync(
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
    public async Task ListMetrics()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}"
        );
        await mock.Client.Monitoring.ContainerApps.ListMetricsAsync(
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
    public async Task ListVolumes()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"resource_id\":\"sample\",\"volumes\":[{\"claim_name\":\"sample\",\"mount_path\":\"sample\",\"name\":\"sample\",\"size\":\"sample\"}]}"
        );
        await mock.Client.Monitoring.ContainerApps.ListVolumesAsync(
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
}
