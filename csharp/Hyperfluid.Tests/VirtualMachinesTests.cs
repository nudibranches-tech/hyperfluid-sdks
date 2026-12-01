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
            "{\"data\":[{\"cpu\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disk\":\"sample\",\"disks\":[{\"guest_path\":\"sample\",\"serial\":\"sample\",\"state\":\"PendingRestart\",\"volume_name\":\"sample\"}],\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\",\"network\":{\"ports\":[{\"container_port\":-123456789,\"name\":\"sample\"}],\"service_state\":\"Ready\"},\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"running\":true,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}"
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
            "{\"cpu\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disk\":\"sample\",\"disks\":[{\"guest_path\":\"sample\",\"serial\":\"sample\",\"state\":\"Attaching\",\"volume_name\":\"sample\"}],\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\",\"network\":{\"ports\":[{\"container_port\":123456789,\"name\":\"sample\"}],\"service_state\":\"Ready\"},\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"running\":true,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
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
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"cpu\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disk\":\"sample\",\"disks\":[{\"guest_path\":\"sample\",\"serial\":\"sample\",\"state\":\"Attaching\",\"volume_name\":\"sample\"}],\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\",\"network\":{\"ports\":[{\"container_port\":123456789,\"name\":\"sample\"}],\"service_state\":\"Ready\"},\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"running\":true,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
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
}
