// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class VirtualMachinesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"data\":[{\"cpu\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disk\":\"sample\",\"disks\":[{\"guest_path\":\"sample\",\"serial\":\"sample\",\"state\":\"PendingStart\",\"volume_name\":\"sample\"}],\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\",\"network\":{\"ports\":[{\"container_port\":-123456789,\"name\":\"sample\"}],\"service_state\":\"ApplyFailed\"},\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"running\":true,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
        );
        await mock.Client.VirtualMachines.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateCrd()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"cpu\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"disk\":\"sample\",\"disks\":[{\"guest_path\":\"sample\",\"serial\":\"sample\",\"state\":\"PendingRestart\",\"volume_name\":\"sample\"}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\",\"network\":{\"ports\":[{\"container_port\":2147483647,\"name\":\"sample\"}],\"service_state\":\"InvalidName\"},\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"running\":true,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.VirtualMachines.CreateCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateVirtualMachineCrdRequestBody>(
                "{\"cpu\":\"sample\",\"disk\":\"sample\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveImageCatalog()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"sources\":[{\"images\":[{\"description\":\"sample\",\"key\":\"sample\"}],\"name\":\"sample\"}]}"
        );
        await mock.Client.VirtualMachines.RetrieveImageCatalogAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/image-catalog",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListTags()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"tags\":[\"sample\"]}");
        await mock.Client.VirtualMachines.ListTagsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/tags",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"cpu\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"disk\":\"sample\",\"disks\":[{\"guest_path\":\"sample\",\"serial\":\"sample\",\"state\":\"PendingRestart\",\"volume_name\":\"sample\"}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\",\"network\":{\"ports\":[{\"container_port\":2147483647,\"name\":\"sample\"}],\"service_state\":\"InvalidName\"},\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"running\":true,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.VirtualMachines.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.VirtualMachines.DeleteCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateCrd()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.VirtualMachines.UpdateCrdAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PatchVirtualMachineCrdRequestBody>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveMediaCatalog()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"sources\":[{\"images\":[{\"description\":\"sample\",\"key\":\"sample\"}],\"name\":\"sample\"}]}"
        );
        await mock.Client.VirtualMachines.RetrieveMediaCatalogAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/media-catalog",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeletePendingChanges()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.VirtualMachines.DeletePendingChangesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/pending-changes",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Restart()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"restart_request\":\"sample\"}");
        await mock.Client.VirtualMachines.RestartAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/restart",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RootDiskRelease()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"volume_name\":\"sample\"}");
        await mock.Client.VirtualMachines.RootDiskReleaseAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ReleaseRootDiskRequestBody>("{\"volume_name\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/root-disk/release",
            },
            mock.Requests
        );
    }
}
