// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class RegistryViewsTests
{
    [Fact]
    public async Task RetrieveOrganizationHarborRegistryCatalog()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"repositories\":[{\"harbor\":\"sample\",\"image\":\"sample\",\"project\":\"sample\",\"repository\":\"sample\"}]}"
        );
        await mock.Client.RegistryViews.RetrieveOrganizationHarborRegistryCatalogAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/catalog",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationHarborRegistry()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"schedule\":\"sample\",\"suspended\":true}");
        await mock.Client.RegistryViews.RetrieveOrganizationHarborRegistryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/gc",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RegistryOrganizationHarbor()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.RegistryViews.RegistryOrganizationHarborAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/gc",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveOrganizationHarborRegistryUsage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"approximate_size_bytes\":-9007199254740993,\"byte_usage_pending\":true,\"projects\":[{\"approximate_size_bytes\":-9007199254740993,\"project\":\"sample\",\"repository_count\":9007199254740993,\"tag_count\":9007199254740993}],\"repository_count\":-9007199254740993,\"tag_count\":-9007199254740993}"
        );
        await mock.Client.RegistryViews.RetrieveOrganizationHarborRegistryUsageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/usage",
            },
            mock.Requests
        );
    }
}
