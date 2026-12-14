// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AirflowConnectionsTests
{
    [Fact]
    public async Task ListOrganizationAirflowForeignConnections()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"connections\":[{\"conn_id\":\"sample\",\"conn_type\":\"sample\",\"reachability\":\"disabled_by_rule\"}],\"truncated\":false}"
        );
        await mock.Client.AirflowConnections.ListOrganizationAirflowForeignConnectionsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/foreign-connections",
            },
            mock.Requests
        );
    }
}
