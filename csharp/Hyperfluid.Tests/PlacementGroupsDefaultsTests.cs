// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class PlacementGroupsDefaultsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"items\":[{\"editable\":false,\"effective\":true,\"group\":\"sample\",\"product\":\"VirtualMachine\",\"shared_pool\":true}]}"
        );
        await mock.Client.PlacementGroups.Defaults.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/placement-groups/defaults" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.PlacementGroups.Defaults.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetPlacementDefaultRequest>(
                "{\"product\":\"ManagedPostgreSQL\"}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/placement-groups/defaults" },
            mock.Requests
        );
    }
}
