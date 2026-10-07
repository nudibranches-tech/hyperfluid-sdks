// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsPreviewPortsTests
{
    [Fact]
    public async Task ListDevWorkstationPorts()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"ports\":[{\"declared\":false,\"detected\":false,\"port\":2147483647}],\"skipped\":[{\"port\":-123456789,\"reason\":\"sample\"}]}"
        );
        await mock.Client.DevWorkstationsPreviewPorts.ListDevWorkstationPortsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ports" }, mock.Requests);
    }
}
