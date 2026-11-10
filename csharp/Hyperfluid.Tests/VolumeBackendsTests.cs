// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class VolumeBackendsTests
{
    [Fact]
    public async Task RetrieveOrganizationHarborStorageBudget()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"budget\":{},\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_slug\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"updated_by\":\"sample\"}"
        );
        await mock.Client.VolumeBackends.RetrieveOrganizationHarborStorageBudgetAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateOrganizationHarborStorageBudget()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"budget\":{},\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_slug\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"updated_by\":\"sample\"}"
        );
        await mock.Client.VolumeBackends.UpdateOrganizationHarborStorageBudgetAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.HarborStorageBudget>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteOrganizationHarborStorageBudget()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.VolumeBackends.DeleteOrganizationHarborStorageBudgetAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationStorageBudgets()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"budgets\":[{\"budget\":{},\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"harbor_slug\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"updated_by\":\"sample\"}]}"
        );
        await mock.Client.VolumeBackends.ListOrganizationStorageBudgetsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budgets" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListOrganizationStorageLimits()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"backends\":[\"sample\"],\"cells\":[{\"inert\":false,\"key\":\"sample\",\"over_limit\":true,\"scope\":\"backend_product\",\"status\":\"ok\",\"unit\":\"sample\"}],\"harbors\":[{\"budget\":{},\"cells\":[{\"budget\":-9007199254740993,\"clipped\":true,\"effective\":-9007199254740993,\"key\":\"sample\",\"over_limit\":false,\"scope\":\"total\",\"status\":\"ok\",\"usage\":9007199254740993}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_slug\":\"sample\"}],\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"products\":[\"VirtualMachine\"],\"unplaced_gib\":9007199254740993}"
        );
        await mock.Client.VolumeBackends.ListOrganizationStorageLimitsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-limits" },
            mock.Requests
        );
    }

    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"catalogue\":\"Enforced\",\"items\":[{\"access_modes\":[\"ReadWriteOnce\"],\"display_name\":\"sample\",\"id\":\"sample\",\"is_default\":false,\"ready\":false,\"volume_modes\":[\"Filesystem\"]}]}"
        );
        await mock.Client.VolumeBackends.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backends" },
            mock.Requests
        );
    }
}
