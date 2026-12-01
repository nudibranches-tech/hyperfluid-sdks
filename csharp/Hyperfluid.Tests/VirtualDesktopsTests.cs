// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class VirtualDesktopsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"items\":[{\"clipboard\":false,\"file_transfer\":false,\"guest_username\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"open_sessions\":2147483647,\"ready\":false,\"virtual_machine_id\":\"00000000-0000-0000-0000-000000000000\"}]}"
        );
        await mock.Client.VirtualDesktops.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateOrganizationVirtualMachineDesktopSession()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"clipboard\":false,\"destination\":\"sample\",\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"file_transfer\":true,\"gateway_url\":\"sample\",\"password\":\"sample\",\"session_expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"session_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"token\":\"sample\",\"username\":\"sample\"}"
        );
        await mock.Client.VirtualDesktops.CreateOrganizationVirtualMachineDesktopSessionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop-sessions",
            },
            mock.Requests
        );
    }
}
