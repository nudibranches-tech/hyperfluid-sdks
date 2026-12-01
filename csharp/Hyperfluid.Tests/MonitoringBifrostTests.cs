// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class MonitoringBifrostTests
{
    [Fact]
    public async Task ListEvents()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"end\":-9007199254740993,\"events\":[{\"ts\":\"sample\"}],\"range\":\"sample\",\"start\":-9007199254740993}"
        );
        await mock.Client.Monitoring.Bifrost.ListEventsAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/bifrost/events" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOverview()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"distinct_principals\":-9007199254740993,\"distinct_tables\":9007199254740993,\"end\":-9007199254740993,\"error_rate\":-0.000123456789,\"range\":\"sample\",\"start\":-9007199254740993,\"total_queries\":-9007199254740993}"
        );
        await mock.Client.Monitoring.Bifrost.RetrieveOverviewAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/bifrost/overview" },
            mock.Requests
        );
    }
}
