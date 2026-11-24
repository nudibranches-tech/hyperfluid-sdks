// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class VirtualMachinesDisksTests
{
    [Fact]
    public async Task Attach()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"cpu\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disk\":\"sample\",\"disks\":[{\"guest_path\":\"sample\",\"serial\":\"sample\",\"state\":\"PendingRestart\",\"volume_name\":\"sample\"}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\",\"network\":{\"ports\":[{\"container_port\":123456789,\"name\":\"sample\"}],\"service_state\":\"NotRequired\"},\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"running\":false,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.VirtualMachines.Disks.AttachAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AttachVirtualMachineDiskRequestBody>(
                "{\"serial\":\"sample\",\"volume_name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/disks",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Detach()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"cpu\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disk\":\"sample\",\"disks\":[{\"guest_path\":\"sample\",\"serial\":\"sample\",\"state\":\"PendingRestart\",\"volume_name\":\"sample\"}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\",\"network\":{\"ports\":[{\"container_port\":123456789,\"name\":\"sample\"}],\"service_state\":\"NotRequired\"},\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"running\":false,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.VirtualMachines.Disks.DetachAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "volume_name"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/disks/volume_name",
            },
            mock.Requests
        );
    }
}
