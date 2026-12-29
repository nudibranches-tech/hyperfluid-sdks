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
            "{\"items\":[{\"clipboard\":false,\"file_transfer\":true,\"guest_username\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"open_sessions\":-2147483648,\"ready\":false,\"transport\":{\"bluewarp_ready\":false,\"restart_required\":true},\"virtual_machine_id\":\"00000000-0000-0000-0000-000000000000\"}]}"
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
            "{\"channels\":{\"audio\":{\"in\":\"not_on_this_desktop\",\"out\":\"off_by_organization\"},\"clipboard\":{\"from_desktop\":\"allowed\",\"to_desktop\":\"not_on_this_desktop\"},\"display\":{\"resize\":\"next_session\"},\"drive\":{\"read\":\"off_while_recording\",\"write\":\"off_while_recording\"},\"file\":{\"from_desktop\":\"off_while_recording\",\"to_desktop\":\"next_session\"}},\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"grants\":[\"audio_in\"],\"host_certificate_hashes\":[\"sample\"],\"host_identity_sha256\":\"sample\",\"lease_seconds\":9007199254740993,\"output\":{\"fps\":2147483647,\"height\":2147483647,\"width\":123456789},\"relay_url\":\"sample\",\"session_expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"session_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ticket\":\"sample\",\"token\":\"sample\"}"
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
            "{\"channels\":{\"audio\":{\"in\":\"not_on_this_desktop\",\"out\":\"off_by_organization\"},\"clipboard\":{\"from_desktop\":\"allowed\",\"to_desktop\":\"not_on_this_desktop\"},\"display\":{\"resize\":\"next_session\"},\"drive\":{\"read\":\"off_while_recording\",\"write\":\"off_while_recording\"},\"file\":{\"from_desktop\":\"off_while_recording\",\"to_desktop\":\"next_session\"}},\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"grants\":[\"audio_in\"],\"token\":\"sample\"}"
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
    public async Task UpdateOrganizationVirtualMachineDesktopChannels()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"clipboard\":false,\"file_transfer\":false,\"guest_username\":\"sample\",\"owner_is_member\":false,\"owner_user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ready\":false}"
        );
        await mock.Client.VirtualDesktops.UpdateOrganizationVirtualMachineDesktopChannelsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.OptOutOfDesktopChannelsBody>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop/channels",
            },
            mock.Requests
        );
    }
}
