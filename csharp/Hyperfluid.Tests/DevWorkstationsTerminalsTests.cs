// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsTerminalsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(200, "application/json", "[\"sample\"]");
        await mock.Client.DevWorkstations.Terminals.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstations.Terminals.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[] { "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(200, "application/json", "[\"sample\"]");
        await mock.Client.DevWorkstations.Terminals.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            PerseidMock.Decode<global::Hyperfluid.Models.RenameTerminalRequest>("{\"name\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name" },
            mock.Requests
        );
    }
}
