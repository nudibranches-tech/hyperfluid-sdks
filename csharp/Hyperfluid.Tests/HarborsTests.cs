// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class HarborsTests
{
    [Fact]
    public async Task ListDataDocks()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"connection_kind\":{\"type\":\"TrinoInternal\",\"content\":{\"worker_replicas\":123456789}},\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"host\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"port\":123456789,\"refresh_interval\":-2147483648,\"slug\":\"sample\",\"status\":\"Deleting\"}]"
        );
        await mock.Client.Harbors.ListDataDocksAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks" }, mock.Requests);
    }

    [Fact]
    public async Task EnableSqlEngine()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"data_dock_slug\":\"sample\"}");
        await mock.Client.Harbors.EnableSqlEngineAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.EnableSqlEngineRequest>(
                "{\"name\":\"sample\",\"slug\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql-engine/enable" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationEnvironmentsDirectory()
    {
        using var mock = new PerseidMock(200, "application/json", "[{\"name\":\"sample\",\"slug\":\"sample\"}]");
        await mock.Client.Harbors.ListOrganizationEnvironmentsDirectoryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/directory" },
            mock.Requests
        );
    }

    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"namespace\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"slug\":\"sample\"}]"
        );
        await mock.Client.Harbors.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors" }, mock.Requests);
    }

    [Fact]
    public async Task RetrieveGovernance()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"discoverable\":true}");
        await mock.Client.Harbors.RetrieveGovernanceAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/governance",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateGovernance()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"discoverable\":true}");
        await mock.Client.Harbors.UpdateGovernanceAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.EnvironmentGovernance>("{\"discoverable\":true}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/governance",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveNetworkIsolation()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"network_isolation\":\"strict\"}");
        await mock.Client.Harbors.RetrieveNetworkIsolationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-isolation",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateNetworkIsolation()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"network_isolation\":\"strict\"}");
        await mock.Client.Harbors.UpdateNetworkIsolationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetHarborNetworkIsolationRequest>(
                "{\"network_isolation\":\"strict\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-isolation",
            },
            mock.Requests
        );
    }
}
