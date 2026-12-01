// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class PlacementGroupsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"choice_allowed\":false,\"items\":[{\"id\":\"sample\",\"is_default\":false,\"machine_count\":2147483647,\"shared_pool\":false,\"zone_count\":-123456789}],\"spread\":\"Required\"}"
        );
        await mock.Client.PlacementGroups.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/placement-groups" },
            mock.Requests
        );
    }
}
