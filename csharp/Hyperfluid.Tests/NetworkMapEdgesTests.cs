// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class NetworkMapEdgesTests
{
    [Fact]
    public async Task Cut()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"edge_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"
        );
        await mock.Client.NetworkMap.Edges.CutAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.EdgeActionBody>("{\"reason\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map/edges/3fa85f64-5717-4562-b3fc-2c963f66afa6/cut",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Restore()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"edge_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"
        );
        await mock.Client.NetworkMap.Edges.RestoreAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.EdgeActionBody>("{\"reason\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map/edges/3fa85f64-5717-4562-b3fc-2c963f66afa6/restore",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveTraffic()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"available\":false,\"drop_reasons\":[{\"flows\":-9007199254740993,\"policy_denied\":false,\"reason\":\"sample\"}],\"drop_reasons_available\":false,\"dropped_per_sec\":[{\"at\":\"2023-12-31T23:59:59.999-05:30\"}],\"forwarded_per_sec\":[{\"at\":\"2023-12-31T23:59:59.999-05:30\"}],\"from\":\"2024-03-15T10:30:45.123+02:00\",\"matched\":false,\"scope\":\"into_destination\",\"step_secs\":-9007199254740993,\"to\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.NetworkMap.Edges.RetrieveTrafficAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map/edges/3fa85f64-5717-4562-b3fc-2c963f66afa6/traffic",
            },
            mock.Requests
        );
    }
}
