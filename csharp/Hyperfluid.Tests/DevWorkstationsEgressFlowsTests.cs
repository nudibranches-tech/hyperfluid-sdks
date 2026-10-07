// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsEgressFlowsTests
{
    [Fact]
    public async Task ListDevWorkstationEgressFlows()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"flows\":[{\"count\":-9007199254740993,\"destination\":\"sample\",\"kind\":\"identity\",\"last_seen\":\"2024-03-15T10:30:45.123+02:00\",\"verdict\":\"forwarded\"}],\"window_secs\":9007199254740993}"
        );
        await mock.Client.DevWorkstationsEgressFlows.ListDevWorkstationEgressFlowsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/flows" },
            mock.Requests
        );
    }
}
