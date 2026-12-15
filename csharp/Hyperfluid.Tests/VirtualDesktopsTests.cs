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
            "{\"items\":[{\"clipboard\":false,\"file_transfer\":false,\"guest_username\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"open_sessions\":2147483647,\"ready\":false,\"transport\":{\"bluewarp_allowed\":true,\"bluewarp_available\":true,\"bluewarp_ready\":true,\"default\":\"bluewarp\",\"rdp_allowed\":true},\"virtual_machine_id\":\"00000000-0000-0000-0000-000000000000\"}]}"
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
    public async Task CreateOrganizationVirtualMachineBluewarpSession()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"grants\":[\"view\"],\"host_certificate_hashes\":[\"sample\"],\"host_identity_sha256\":\"sample\",\"lease_seconds\":-9007199254740993,\"output\":{\"fps\":-123456789,\"height\":123456789,\"width\":2147483647},\"relay_url\":\"sample\",\"session_expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"session_id\":\"00000000-0000-0000-0000-000000000000\",\"ticket\":\"sample\",\"token\":\"sample\"}"
        );
        await mock.Client.VirtualDesktops.CreateOrganizationVirtualMachineBluewarpSessionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.OpenVirtualDesktopBluewarpSessionBody>(
                "{\"client\":\"native\",\"key_algorithm\":\"Ed25519\",\"key_thumbprint\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/bluewarp-sessions",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RenewOrganizationVirtualMachineBluewarpSession()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"grants\":[\"view\"],\"token\":\"sample\"}"
        );
        await mock.Client.VirtualDesktops.RenewOrganizationVirtualMachineBluewarpSessionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/bluewarp-sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/renew",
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

    [Fact]
    public async Task UpdateOrganizationVirtualMachineDesktopTransport()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.VirtualDesktops.UpdateOrganizationVirtualMachineDesktopTransportAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SetVirtualDesktopTransportBody>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop-transport",
            },
            mock.Requests
        );
    }
}
