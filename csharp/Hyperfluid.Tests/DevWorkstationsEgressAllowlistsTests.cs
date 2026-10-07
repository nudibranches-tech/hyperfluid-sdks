// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsEgressAllowlistsTests
{
    [Fact]
    public async Task ListDevHarborEgressAllowlists()
    {
        using var mock = new PerseidMock(200, "application/json", "[{\"fqdns\":[\"sample\"],\"name\":\"sample\"}]");
        await mock.Client.DevWorkstationsEgressAllowlists.ListDevHarborEgressAllowlistsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateDevHarborEgressAllowlist()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"fqdns\":[\"sample\"],\"name\":\"sample\"}");
        await mock.Client.DevWorkstationsEgressAllowlists.CreateDevHarborEgressAllowlistAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateOrUpdateEgressAllowlistRequest>(
                "{\"fqdns\":[\"sample\"]}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveDevHarborEgressAllowlist()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"fqdns\":[\"sample\"],\"name\":\"sample\"}");
        await mock.Client.DevWorkstationsEgressAllowlists.RetrieveDevHarborEgressAllowlistAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[] { "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateDevHarborEgressAllowlist()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"fqdns\":[\"sample\"],\"name\":\"sample\"}");
        await mock.Client.DevWorkstationsEgressAllowlists.UpdateDevHarborEgressAllowlistAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            PerseidMock.Decode<global::Hyperfluid.Models.CreateOrUpdateEgressAllowlistRequest>(
                "{\"fqdns\":[\"sample\"]}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteDevHarborEgressAllowlist()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsEgressAllowlists.DeleteDevHarborEgressAllowlistAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[] { "DELETE /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name" },
            mock.Requests
        );
    }
}
