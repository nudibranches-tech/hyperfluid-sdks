// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class SuperResourceGroupsHandlersTests
{
    [Fact]
    public async Task ListDataDockResourceGroups()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"catch_all_group\":\"sample\"}");
        await mock.Client.SuperResourceGroupsHandlers.ListDataDockResourceGroupsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/resource-groups" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateDataDockResourceGroups()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.SuperResourceGroupsHandlers.UpdateDataDockResourceGroupsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateDataDockResourceGroupsRequestBody>("{}")
        );
        Assert.Equal(
            new[] { "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/resource-groups" },
            mock.Requests
        );
    }
}
