// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class MonitoringContainerAppsCustomMetricsTests
{
    [Fact]
    public async Task ListNames()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"names\":[\"sample\"],\"range\":\"sample\",\"resource_id\":\"sample\"}"
        );
        await mock.Client.Monitoring.ContainerApps.CustomMetrics.ListNamesAsync(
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
    public async Task Query()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"range\":\"sample\",\"resource_id\":\"sample\",\"series\":[{\"label\":\"sample\",\"labels\":{\"alpha\":\"sample\"},\"points\":[{\"ts\":9007199254740993}]}],\"start\":-9007199254740993,\"step_seconds\":9007199254740993,\"truncated\":false}"
        );
        await mock.Client.Monitoring.ContainerApps.CustomMetrics.QueryAsync(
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
}
